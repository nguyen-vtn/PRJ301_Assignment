package controller;

import dal.NotificationDAO;
import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.Notification;
import model.User;

@WebServlet(name = "NotificationListServlet", urlPatterns = {
    "/teacher/notifications",
    "/manager/notifications",
    "/kitchen/notifications"
})
public class NotificationListServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");

        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        NotificationDAO dao = new NotificationDAO();
        List<Notification> notifications = dao.getNotificationsByUserID(user.getUserID());

        request.setAttribute("notifications", notifications);
        request.getRequestDispatcher("/shared/notification-list.jsp").forward(request, response);
    }
}
