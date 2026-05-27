package controller;

import dal.MenuDAO;
import dal.MenuDetailDAO;
import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Menu;
import model.MenuDetail;

@WebServlet(name = "MenuDetailServlet", urlPatterns = {"/manager/menu-detail"})
public class MenuDetailServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int menuID = Integer.parseInt(request.getParameter("menuID"));

            MenuDAO menuDAO = new MenuDAO();
            MenuDetailDAO detailDAO = new MenuDetailDAO();

            Menu menu = menuDAO.getMenuByID(menuID);
            List<MenuDetail> details = detailDAO.getMenuDetailsByMenuID(menuID);

            if (menu == null) {
                response.sendRedirect(request.getContextPath() + "/manager/menus");
                return;
            }

            request.setAttribute("menu", menu);
            request.setAttribute("details", details);
            request.getRequestDispatcher("/manager/menu-detail.jsp").forward(request, response);

        } catch (Exception e) {
            response.sendRedirect(request.getContextPath() + "/manager/menus");
        }
    }
}
