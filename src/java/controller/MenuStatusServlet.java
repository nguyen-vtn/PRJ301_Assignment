package controller;

import dal.MenuDAO;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "MenuStatusServlet", urlPatterns = {"/manager/menu-status"})
public class MenuStatusServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int menuID = Integer.parseInt(request.getParameter("id"));
            boolean status = Boolean.parseBoolean(request.getParameter("status"));

            MenuDAO dao = new MenuDAO();
            dao.updateMenuStatus(menuID, status);

        } catch (Exception e) {
            System.out.println("Change menu status error: " + e.getMessage());
        }

        response.sendRedirect(request.getContextPath() + "/manager/menus");
    }
}
