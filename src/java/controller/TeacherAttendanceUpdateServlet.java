package controller;

import dal.AttendanceDAO;
import dal.SystemLogDAO;
import java.io.IOException;
import java.sql.Date;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.User;

@WebServlet(name = "TeacherAttendanceUpdateServlet", urlPatterns = {"/teacher/attendance-update"})
public class TeacherAttendanceUpdateServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        HttpSession session = request.getSession();
        User teacher = (User) session.getAttribute("user");

        if (teacher == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        try {
            int studentID = Integer.parseInt(request.getParameter("studentID"));
            Date attendanceDate = Date.valueOf(request.getParameter("attendanceDate"));
            String status = request.getParameter("status");

            boolean isCharged = true;
            String note = "Giáo viên cập nhật điểm danh.";

            if ("Absent".equals(status)) {
                note = "Giáo viên xác nhận học sinh nghỉ học.";
            } else if ("Present".equals(status)) {
                note = "Giáo viên xác nhận học sinh có mặt.";
            }

            AttendanceDAO dao = new AttendanceDAO();
            boolean success = dao.saveTeacherAttendance(
                    studentID,
                    attendanceDate,
                    status,
                    teacher.getUserID(),
                    isCharged,
                    note
            );

            if (success) {
                SystemLogDAO logDAO = new SystemLogDAO();
                logDAO.addLog(
                        teacher.getUserID(),
                        "UPDATE_ATTENDANCE",
                        "Attendance",
                        studentID,
                        "Giáo viên cập nhật điểm danh học sinh ID = " + studentID
                        + " ngày " + attendanceDate
                        + " trạng thái " + status
                );
            }

            response.sendRedirect(request.getContextPath()
                    + "/teacher/attendance?date=" + attendanceDate);

        } catch (Exception e) {
            System.out.println("Teacher update attendance error: " + e.getMessage());
            response.sendRedirect(request.getContextPath() + "/teacher/attendance");
        }
    }
}
