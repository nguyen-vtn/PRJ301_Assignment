/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import dal.UserDAO;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.User;

/**
 *
 * @author VuongNguyen
 */
@WebServlet(name = "LoginServlet", urlPatterns = {"/login"})
public class LoginServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("login.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        UserDAO dao = new UserDAO();
        User user = dao.login(username, password);

        if (user == null) {
            request.setAttribute("error", "Sai tài khoản hoặc mật khẩu!");
            request.getRequestDispatcher("login.jsp").forward(request, response);
            return;
        }

        if (user.getStatus() == 2) {
            request.setAttribute("error", "Tài khoản của bạn đã bị khóa. Vui lòng liên hệ quản trị viên.");
            request.getRequestDispatcher("login.jsp").forward(request, response);
            return;
        }

        if (user.getStatus() == 0) {
            request.setAttribute("error", "Tài khoản của bạn đang chờ duyệt.");
            request.getRequestDispatcher("login.jsp").forward(request, response);
            return;
        }

        HttpSession session = request.getSession();
        session.setAttribute("user", user);

        String role = user.getRoleName();

        if ("Admin".equals(role)) {
            response.sendRedirect(request.getContextPath() + "/admin/home.jsp");
        } else if ("Manager".equals(role)) {
            response.sendRedirect(request.getContextPath() + "/manager/home.jsp");
        } else if ("Teacher".equals(role)) {
            response.sendRedirect(request.getContextPath() + "/teacher/home.jsp");
        } else if ("Parent".equals(role)) {
            response.sendRedirect(request.getContextPath() + "/parent/home.jsp");
        } else if ("KitchenStaff".equals(role)) {
            response.sendRedirect(request.getContextPath() + "/kitchen/home.jsp");
        } else {
            response.sendRedirect(request.getContextPath() + "/login");
        }
    }
}
