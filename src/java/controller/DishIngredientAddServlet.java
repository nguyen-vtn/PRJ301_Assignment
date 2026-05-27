package controller;

import dal.DishDAO;
import dal.IngredientDAO;
import dal.DishIngredientDAO;
import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Dish;
import model.Ingredient;

@WebServlet(name = "DishIngredientAddServlet", urlPatterns = {"/manager/dish-ingredient-add"})
public class DishIngredientAddServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        DishDAO dishDAO = new DishDAO();
        IngredientDAO ingredientDAO = new IngredientDAO();

        List<Dish> dishes = dishDAO.getActiveDishes();
        List<Ingredient> ingredients = ingredientDAO.getActiveIngredients();

        request.setAttribute("dishes", dishes);
        request.setAttribute("ingredients", ingredients);
        request.getRequestDispatcher("/manager/dish-ingredient-add.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        int dishID = Integer.parseInt(request.getParameter("dishID"));
        int ingredientID = Integer.parseInt(request.getParameter("ingredientID"));
        double quantityPerStudent = Double.parseDouble(request.getParameter("quantityPerStudent"));

        DishIngredientDAO dao = new DishIngredientDAO();
        boolean success = dao.addDishIngredient(dishID, ingredientID, quantityPerStudent);

        if (success) {
            response.sendRedirect(request.getContextPath() + "/manager/dish-ingredients");
        } else {
            DishDAO dishDAO = new DishDAO();
            IngredientDAO ingredientDAO = new IngredientDAO();

            request.setAttribute("dishes", dishDAO.getActiveDishes());
            request.setAttribute("ingredients", ingredientDAO.getActiveIngredients());
            request.setAttribute("error", "Không thể thêm nguyên liệu cho món ăn.");
            request.getRequestDispatcher("/manager/dish-ingredient-add.jsp").forward(request, response);
        }
    }
}
