package controller;

import dal.IngredientDAO;
import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Ingredient;

@WebServlet(name = "IngredientListServlet", urlPatterns = {"/manager/ingredients"})
public class IngredientListServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        IngredientDAO dao = new IngredientDAO();
        List<Ingredient> ingredients = dao.getAllIngredients();

        request.setAttribute("ingredients", ingredients);
        request.getRequestDispatcher("/manager/ingredient-list.jsp").forward(request, response);
    }
}
