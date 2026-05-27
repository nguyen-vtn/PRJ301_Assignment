package controller;

import dal.DishDAO;
import dal.MealTypeDAO;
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
import model.MenuDetail;

@WebServlet(name = "MenuDetailEditServlet", urlPatterns = {"/manager/menu-detail-edit"})
public class MenuDetailEditServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int menuDetailID = Integer.parseInt(request.getParameter("id"));

            MenuDetailDAO detailDAO = new MenuDetailDAO();
            MealTypeDAO mealTypeDAO = new MealTypeDAO();
            DishDAO dishDAO = new DishDAO();

            MenuDetail detail = detailDAO.getMenuDetailByID(menuDetailID);
            List<MealType> mealTypes = mealTypeDAO.getAllMealTypes();
            List<Dish> dishes = dishDAO.getActiveDishes();

            if (detail == null) {
                response.sendRedirect(request.getContextPath() + "/manager/menus");
                return;
            }

            request.setAttribute("detail", detail);
            request.setAttribute("mealTypes", mealTypes);
            request.setAttribute("dishes", dishes);
            request.getRequestDispatcher("/manager/menu-detail-edit.jsp").forward(request, response);

        } catch (Exception e) {
            response.sendRedirect(request.getContextPath() + "/manager/menus");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        try {
            int menuDetailID = Integer.parseInt(request.getParameter("menuDetailID"));
            int menuID = Integer.parseInt(request.getParameter("menuID"));
            Date menuDate = Date.valueOf(request.getParameter("menuDate"));
            int mealTypeID = Integer.parseInt(request.getParameter("mealTypeID"));
            int dishID = Integer.parseInt(request.getParameter("dishID"));

            MenuDetailDAO dao = new MenuDetailDAO();
            boolean success = dao.updateMenuDetail(menuDetailID, menuDate, mealTypeID, dishID);

            if (success) {
                response.sendRedirect(request.getContextPath() + "/manager/menu-detail?menuID=" + menuID);
            } else {
                response.sendRedirect(request.getContextPath() + "/manager/menu-detail-edit?id=" + menuDetailID);
            }

        } catch (Exception e) {
            response.sendRedirect(request.getContextPath() + "/manager/menus");
        }
    }
}
