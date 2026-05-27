package controller;

import dal.AttendanceDAO;
import dal.NotificationDAO;
import dal.StudentDAO;
import dal.SystemLogDAO;
import java.io.IOException;
import java.sql.Date;
import java.time.LocalTime;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.Student;
import model.User;

@WebServlet(name = "ParentAbsenceServlet", urlPatterns = {"/parent/report-absence"})
public class ParentAbsenceServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        User parent = (User) session.getAttribute("user");

        if (parent == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        request.getRequestDispatcher("/parent/report-absence.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        try {
            HttpSession session = request.getSession();
            User parent = (User) session.getAttribute("user");

            if (parent == null) {
                response.sendRedirect(request.getContextPath() + "/login");
                return;
            }

            int studentID = Integer.parseInt(request.getParameter("studentID"));
            Date attendanceDate = Date.valueOf(request.getParameter("attendanceDate"));
            String noteInput = request.getParameter("note");

            StudentDAO studentDAO = new StudentDAO();

            if (!studentDAO.isChildOfParent(studentID, parent.getUserID())) {
                response.sendRedirect(request.getContextPath() + "/parent/children");
                return;
            }

            AttendanceDAO attendanceDAO = new AttendanceDAO();

            if (attendanceDAO.hasAttendance(studentID, attendanceDate)) {
                request.setAttribute("error", "Bạn đã báo nghỉ hoặc đã có điểm danh cho ngày này.");
                request.getRequestDispatcher("/parent/report-absence.jsp").forward(request, response);
                return;
            }

            LocalTime now = LocalTime.now();
            boolean isCharged = !now.isBefore(LocalTime.of(7, 0));

            String reasonText = "Không có lý do cụ thể";
            if (noteInput != null && !noteInput.trim().isEmpty()) {
                reasonText = noteInput.trim();
            }

            String chargedText = isCharged
                    ? "Báo sau 7h nên vẫn tính suất ăn."
                    : "Báo trước 7h nên không tính suất ăn.";

            String note = chargedText + " Lý do phụ huynh nhập: " + reasonText;

            int attendanceID = attendanceDAO.reportAbsence(
                    studentID,
                    attendanceDate,
                    parent.getUserID(),
                    isCharged,
                    note
            );

            if (attendanceID > 0) {
                Student student = null;
                List<Student> children = studentDAO.getStudentsByParentID(parent.getUserID());

                for (Student s : children) {
                    if (s.getStudentID() == studentID) {
                        student = s;
                        break;
                    }
                }

                String studentName = student != null ? student.getStudentName() : "ID = " + studentID;
                String className = student != null ? student.getClassName() : "Không rõ lớp";

                String title = "Thông báo nghỉ học";

                String message = "Phụ huynh: " + parent.getFullName()
                        + "\nHọc sinh: " + studentName
                        + "\nLớp: " + className
                        + "\nNgày nghỉ: " + attendanceDate
                        + "\nLý do: " + reasonText
                        + "\nTrạng thái suất ăn: " + chargedText
                        + "\nYêu cầu: Cần cập nhật lại số lượng suất ăn.";

                NotificationDAO notificationDAO = new NotificationDAO();

                int notificationID = notificationDAO.createNotification(
                        title,
                        message,
                        "ABSENCE_REPORT",
                        attendanceID,
                        parent.getUserID()
                );

                if (notificationID > 0) {
                    notificationDAO.sendAbsenceNotificationToRelatedUsers(notificationID, studentID);
                    attendanceDAO.updateNotificationStatus(attendanceID, "Sent");
                }

                SystemLogDAO logDAO = new SystemLogDAO();
                logDAO.addLog(
                        parent.getUserID(),
                        "REPORT_ABSENCE",
                        "Attendance",
                        attendanceID,
                        "Phụ huynh " + parent.getFullName()
                        + " báo nghỉ cho học sinh " + studentName
                        + ", lớp " + className
                        + ", ngày " + attendanceDate
                        + ", lý do: " + reasonText
                );

                response.sendRedirect(request.getContextPath() + "/parent/children");
            } else {
                request.setAttribute("error", "Không thể báo nghỉ. Vui lòng thử lại.");
                request.getRequestDispatcher("/parent/report-absence.jsp").forward(request, response);
            }

        } catch (Exception e) {
            System.out.println("Parent report absence error: " + e.getMessage());
            request.setAttribute("error", "Dữ liệu không hợp lệ.");
            request.getRequestDispatcher("/parent/report-absence.jsp").forward(request, response);
        }
    }
}
