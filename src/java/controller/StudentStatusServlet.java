package controller;

import dal.StudentDAO;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "StudentStatusServlet", urlPatterns = {"/admin/student-status"})
public class StudentStatusServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int studentID = Integer.parseInt(request.getParameter("id"));
            boolean status = Boolean.parseBoolean(request.getParameter("status"));

            StudentDAO dao = new StudentDAO();
            dao.updateStudentStatus(studentID, status);

        } catch (Exception e) {
            System.out.println("Change student status error: " + e.getMessage());
        }

        response.sendRedirect(request.getContextPath() + "/admin/students");
    }
}
