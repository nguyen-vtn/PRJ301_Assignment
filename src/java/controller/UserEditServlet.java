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
import model.User;

@WebServlet(name = "UserEditServlet", urlPatterns = {"/admin/user-edit"})
public class UserEditServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int userID = Integer.parseInt(request.getParameter("id"));

            UserDAO userDAO = new UserDAO();
            RoleDAO roleDAO = new RoleDAO();

            User editUser = userDAO.getUserByID(userID);
            List<Role> roles = roleDAO.getAllRoles();

            if (editUser == null) {
                response.sendRedirect(request.getContextPath() + "/admin/users");
                return;
            }

            request.setAttribute("editUser", editUser);
            request.setAttribute("roles", roles);
            request.getRequestDispatcher("/admin/user-edit.jsp").forward(request, response);

        } catch (Exception e) {
            response.sendRedirect(request.getContextPath() + "/admin/users");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        try {
            int userID = Integer.parseInt(request.getParameter("userID"));
            String password = request.getParameter("password");
            String fullName = request.getParameter("fullName");
            String email = request.getParameter("email");
            String phone = request.getParameter("phone");
            int roleID = Integer.parseInt(request.getParameter("roleID"));
            int status = Integer.parseInt(request.getParameter("status"));

            UserDAO userDAO = new UserDAO();
            boolean success = userDAO.updateUser(userID, password, fullName, email, phone, roleID, status);

            if (success) {
                response.sendRedirect(request.getContextPath() + "/admin/users");
            } else {
                response.sendRedirect(request.getContextPath() + "/admin/user-edit?id=" + userID);
            }

        } catch (Exception e) {
            response.sendRedirect(request.getContextPath() + "/admin/users");
        }
    }
}
