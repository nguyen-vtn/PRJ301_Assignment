/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import dal.StudentDAO;
import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.Student;
import model.User;

/**
 *
 * @author VuongNguyen
 */
@WebServlet(name = "ParentChildrenServlet", urlPatterns = {"/parent/children"})
public class ParentChildrenServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        User parent = (User) session.getAttribute("user");

        if (parent == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        StudentDAO dao = new StudentDAO();
        List<Student> children = dao.getStudentsByParentID(parent.getUserID());

        request.setAttribute("children", children);
        request.getRequestDispatcher("/parent/children.jsp").forward(request, response);
    }
}
