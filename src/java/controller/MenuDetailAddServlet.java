package controller;

import dal.DishDAO;
import dal.MealTypeDAO;
import dal.MenuDAO;
import dal.MenuDetailDAO;
import java.io.IOException;
import java.sql.Date;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Dish;
import model.MealType;
import model.Menu;

@WebServlet(name = "MenuDetailAddServlet", urlPatterns = {"/manager/menu-detail-add"})
public class MenuDetailAddServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int menuID = Integer.parseInt(request.getParameter("menuID"));

            MenuDAO menuDAO = new MenuDAO();
            MealTypeDAO mealTypeDAO = new MealTypeDAO();
            DishDAO dishDAO = new DishDAO();

            Menu menu = menuDAO.getMenuByID(menuID);
            List<MealType> mealTypes = mealTypeDAO.getAllMealTypes();
            List<Dish> dishes = dishDAO.getActiveDishes();

            if (menu == null) {
                response.sendRedirect(request.getContextPath() + "/manager/menus");
                return;
            }

            request.setAttribute("menu", menu);
            request.setAttribute("mealTypes", mealTypes);
            request.setAttribute("dishes", dishes);
            request.getRequestDispatcher("/manager/menu-detail-add.jsp").forward(request, response);

        } catch (Exception e) {
            response.sendRedirect(request.getContextPath() + "/manager/menus");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        try {
            int menuID = Integer.parseInt(request.getParameter("menuID"));
            Date menuDate = Date.valueOf(request.getParameter("menuDate"));
            int mealTypeID = Integer.parseInt(request.getParameter("mealTypeID"));
            int dishID = Integer.parseInt(request.getParameter("dishID"));

            MenuDetailDAO dao = new MenuDetailDAO();
            boolean success = dao.addMenuDetail(menuID, menuDate, mealTypeID, dishID);

            if (success) {
                response.sendRedirect(request.getContextPath() + "/manager/menu-detail?menuID=" + menuID);
            } else {
                response.sendRedirect(request.getContextPath() + "/manager/menu-detail-add?menuID=" + menuID);
            }

        } catch (Exception e) {
            response.sendRedirect(request.getContextPath() + "/manager/menus");
        }
    }
}
