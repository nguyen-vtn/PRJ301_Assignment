package controller;

import dal.MenuDAO;
import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Menu;

@WebServlet(name = "MenuListServlet", urlPatterns = {"/manager/menus"})
public class MenuListServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        MenuDAO dao = new MenuDAO();
        List<Menu> menus = dao.getAllMenus();

        request.setAttribute("menus", menus);
        request.getRequestDispatcher("/manager/menu-list.jsp").forward(request, response);
    }
}
