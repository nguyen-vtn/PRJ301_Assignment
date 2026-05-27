package controller;

import dal.DishIngredientDAO;
import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.DishIngredient;

@WebServlet(name = "DishIngredientListServlet", urlPatterns = {"/manager/dish-ingredients"})
public class DishIngredientListServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        DishIngredientDAO dao = new DishIngredientDAO();
        List<DishIngredient> list = dao.getAllDishIngredients();

        request.setAttribute("dishIngredients", list);
        request.getRequestDispatcher("/manager/dish-ingredient-list.jsp").forward(request, response);
    }
}
