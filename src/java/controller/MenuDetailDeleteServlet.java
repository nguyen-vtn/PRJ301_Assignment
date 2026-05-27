package controller;

import dal.MenuDetailDAO;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "MenuDetailDeleteServlet", urlPatterns = {"/manager/menu-detail-delete"})
public class MenuDetailDeleteServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int menuID = 0;

        try {
            int menuDetailID = Integer.parseInt(request.getParameter("id"));
            menuID = Integer.parseInt(request.getParameter("menuID"));

            MenuDetailDAO dao = new MenuDetailDAO();
            dao.deleteMenuDetail(menuDetailID);

        } catch (Exception e) {
            System.out.println("Delete menu detail error: " + e.getMessage());
        }

        response.sendRedirect(request.getContextPath() + "/manager/menu-detail?menuID=" + menuID);
    }
}
