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
import model.DishIngredient;
import model.Ingredient;

@WebServlet(name = "DishIngredientEditServlet", urlPatterns = {"/manager/dish-ingredient-edit"})
public class DishIngredientEditServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int dishIngredientID = Integer.parseInt(request.getParameter("id"));

            DishIngredientDAO dishIngredientDAO = new DishIngredientDAO();
            DishDAO dishDAO = new DishDAO();
            IngredientDAO ingredientDAO = new IngredientDAO();

            DishIngredient dishIngredient = dishIngredientDAO.getDishIngredientByID(dishIngredientID);
            List<Dish> dishes = dishDAO.getActiveDishes();
            List<Ingredient> ingredients = ingredientDAO.getActiveIngredients();

            if (dishIngredient == null) {
                response.sendRedirect(request.getContextPath() + "/manager/dish-ingredients");
                return;
            }

            request.setAttribute("dishIngredient", dishIngredient);
            request.setAttribute("dishes", dishes);
            request.setAttribute("ingredients", ingredients);
            request.getRequestDispatcher("/manager/dish-ingredient-edit.jsp").forward(request, response);

        } catch (Exception e) {
            response.sendRedirect(request.getContextPath() + "/manager/dish-ingredients");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        try {
            int dishIngredientID = Integer.parseInt(request.getParameter("dishIngredientID"));
            int dishID = Integer.parseInt(request.getParameter("dishID"));
            int ingredientID = Integer.parseInt(request.getParameter("ingredientID"));
            double quantityPerStudent = Double.parseDouble(request.getParameter("quantityPerStudent"));

            DishIngredientDAO dao = new DishIngredientDAO();
            boolean success = dao.updateDishIngredient(
                    dishIngredientID, dishID, ingredientID, quantityPerStudent
            );

            if (success) {
                response.sendRedirect(request.getContextPath() + "/manager/dish-ingredients");
            } else {
                response.sendRedirect(request.getContextPath() + "/manager/dish-ingredient-edit?id=" + dishIngredientID);
            }

        } catch (Exception e) {
            response.sendRedirect(request.getContextPath() + "/manager/dish-ingredients");
        }
    }
}
