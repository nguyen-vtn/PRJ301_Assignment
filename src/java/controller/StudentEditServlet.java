package controller;

import dal.ClassDAO;
import dal.StudentDAO;
import dal.UserDAO;
import java.io.IOException;
import java.sql.Date;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.ClassRoom;
import model.Student;
import model.User;

@WebServlet(name = "StudentEditServlet", urlPatterns = {"/admin/student-edit"})
public class StudentEditServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int studentID = Integer.parseInt(request.getParameter("id"));

            StudentDAO studentDAO = new StudentDAO();
            ClassDAO classDAO = new ClassDAO();
            UserDAO userDAO = new UserDAO();

            Student student = studentDAO.getStudentByID(studentID);
            List<ClassRoom> classes = classDAO.getActiveClasses();
            List<User> parents = userDAO.getUsersByRole("Parent");

            if (student == null) {
                response.sendRedirect(request.getContextPath() + "/admin/students");
                return;
            }

            request.setAttribute("student", student);
            request.setAttribute("classes", classes);
            request.setAttribute("parents", parents);
            request.getRequestDispatcher("/admin/student-edit.jsp").forward(request, response);

        } catch (Exception e) {
            response.sendRedirect(request.getContextPath() + "/admin/students");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        try {
            int studentID = Integer.parseInt(request.getParameter("studentID"));
            String studentCode = request.getParameter("studentCode");
            String studentName = request.getParameter("studentName");
            Date dateOfBirth = Date.valueOf(request.getParameter("dateOfBirth"));
            boolean gender = Boolean.parseBoolean(request.getParameter("gender"));
            int classID = Integer.parseInt(request.getParameter("classID"));
            int parentID = Integer.parseInt(request.getParameter("parentID"));
            boolean status = Boolean.parseBoolean(request.getParameter("status"));

            StudentDAO studentDAO = new StudentDAO();

            boolean success = studentDAO.updateStudent(
                    studentID, studentCode, studentName, dateOfBirth,
                    gender, classID, parentID, status
            );

            if (success) {
                response.sendRedirect(request.getContextPath() + "/admin/students");
            } else {
                response.sendRedirect(request.getContextPath() + "/admin/student-edit?id=" + studentID);
            }

        } catch (Exception e) {
            response.sendRedirect(request.getContextPath() + "/admin/students");
        }
    }
}
