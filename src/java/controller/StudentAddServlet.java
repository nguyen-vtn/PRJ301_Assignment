/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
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
import model.User;

/**
 *
 * @author VuongNguyen
 */
@WebServlet(name = "StudentAddServlet", urlPatterns = {"/admin/student-add"})
public class StudentAddServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        ClassDAO classDAO = new ClassDAO();
        UserDAO userDAO = new UserDAO();

        List<ClassRoom> classes = classDAO.getActiveClasses();
        List<User> parents = userDAO.getUsersByRole("Parent");

        request.setAttribute("classes", classes);
        request.setAttribute("parents", parents);
        request.getRequestDispatcher("/admin/student-add.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String studentCode = request.getParameter("studentCode");
        String studentName = request.getParameter("studentName");
        Date dateOfBirth = Date.valueOf(request.getParameter("dateOfBirth"));
        boolean gender = Boolean.parseBoolean(request.getParameter("gender"));
        int classID = Integer.parseInt(request.getParameter("classID"));
        int parentID = Integer.parseInt(request.getParameter("parentID"));
        boolean status = Boolean.parseBoolean(request.getParameter("status"));

        StudentDAO studentDAO = new StudentDAO();

        boolean success = studentDAO.addStudent(
                studentCode, studentName, dateOfBirth, gender, classID, parentID, status
        );

        if (success) {
            response.sendRedirect(request.getContextPath() + "/admin/students");
        } else {
            ClassDAO classDAO = new ClassDAO();
            UserDAO userDAO = new UserDAO();

            List<ClassRoom> classes = classDAO.getActiveClasses();
            List<User> parents = userDAO.getUsersByRole("Parent");

            request.setAttribute("classes", classes);
            request.setAttribute("parents", parents);
            request.setAttribute("error", "Không thể thêm học sinh. Mã học sinh có thể đã tồn tại.");
            request.getRequestDispatcher("/admin/student-add.jsp").forward(request, response);
        }
    }
}
