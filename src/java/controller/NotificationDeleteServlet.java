package controller;

import dal.NotificationDAO;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.User;

@WebServlet(name = "NotificationDeleteServlet", urlPatterns = {
    "/teacher/notification-delete",
    "/manager/notification-delete",
    "/kitchen/notification-delete"
})
public class NotificationDeleteServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");

        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        try {
            int userNotificationID = Integer.parseInt(request.getParameter("id"));

            NotificationDAO dao = new NotificationDAO();
            dao.deleteNotificationForUser(userNotificationID, user.getUserID());

        } catch (Exception e) {
            System.out.println("Delete notification error: " + e.getMessage());
        }

        String role = user.getRoleName();

        if ("Teacher".equals(role)) {
            response.sendRedirect(request.getContextPath() + "/teacher/notifications");
        } else if ("Manager".equals(role)) {
            response.sendRedirect(request.getContextPath() + "/manager/notifications");
        } else if ("KitchenStaff".equals(role)) {
            response.sendRedirect(request.getContextPath() + "/kitchen/notifications");
        } else {
            response.sendRedirect(request.getContextPath() + "/login");
        }
    }
}
