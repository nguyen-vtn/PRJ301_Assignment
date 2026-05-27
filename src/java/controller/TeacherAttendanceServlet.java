package controller;

import dal.AttendanceDAO;
import java.io.IOException;
import java.sql.Date;
import java.time.LocalDate;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.Attendance;
import model.User;

@WebServlet(name = "TeacherAttendanceServlet", urlPatterns = {"/teacher/attendance"})
public class TeacherAttendanceServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        User teacher = (User) session.getAttribute("user");

        if (teacher == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        String dateRaw = request.getParameter("date");
        Date attendanceDate;

        if (dateRaw == null || dateRaw.trim().isEmpty()) {
            attendanceDate = Date.valueOf(LocalDate.now());
        } else {
            attendanceDate = Date.valueOf(dateRaw);
        }

        AttendanceDAO dao = new AttendanceDAO();
        List<Attendance> attendanceList = dao.getAttendanceByTeacherAndDate(
                teacher.getUserID(), attendanceDate
        );

        request.setAttribute("attendanceDate", attendanceDate);
        request.setAttribute("attendanceList", attendanceList);
        request.getRequestDispatcher("/teacher/attendance.jsp").forward(request, response);
    }
}