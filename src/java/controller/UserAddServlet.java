package controller;

import dal.RoleDAO;
import dal.UserDAO;
import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Role;

@WebServlet(name = "UserAddServlet", urlPatterns = {"/admin/user-add"})
public class UserAddServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        RoleDAO roleDAO = new RoleDAO();
        List<Role> roles = roleDAO.getAllRoles();

        request.setAttribute("roles", roles);
        request.getRequestDispatcher("/admin/user-add.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String fullName = request.getParameter("fullName");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        int roleID = Integer.parseInt(request.getParameter("roleID"));
        int status = Integer.parseInt(request.getParameter("status"));

        UserDAO userDAO = new UserDAO();
        boolean success = userDAO.addUser(username, password, fullName, email, phone, roleID, status);

        if (success) {
            response.sendRedirect(request.getContextPath() + "/admin/users");
        } else {
            RoleDAO roleDAO = new RoleDAO();
            List<Role> roles = roleDAO.getAllRoles();

            request.setAttribute("roles", roles);
            request.setAttribute("error", "Không thể thêm tài khoản. Username có thể đã tồn tại.");
            request.getRequestDispatcher("/admin/user-add.jsp").forward(request, response);
        }
    }
}