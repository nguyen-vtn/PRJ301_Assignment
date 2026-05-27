package controller;

import dal.IngredientDAO;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Ingredient;

@WebServlet(name = "IngredientEditServlet", urlPatterns = {"/manager/ingredient-edit"})
public class IngredientEditServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int ingredientID = Integer.parseInt(request.getParameter("id"));

            IngredientDAO dao = new IngredientDAO();
            Ingredient ingredient = dao.getIngredientByID(ingredientID);

            if (ingredient == null) {
                response.sendRedirect(request.getContextPath() + "/manager/ingredients");
                return;
            }

            request.setAttribute("ingredient", ingredient);
            request.getRequestDispatcher("/manager/ingredient-edit.jsp").forward(request, response);

        } catch (Exception e) {
            response.sendRedirect(request.getContextPath() + "/manager/ingredients");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        try {
            int ingredientID = Integer.parseInt(request.getParameter("ingredientID"));
            String ingredientName = request.getParameter("ingredientName");
            String unit = request.getParameter("unit");
            double quantityInStock = Double.parseDouble(request.getParameter("quantityInStock"));
            boolean status = Boolean.parseBoolean(request.getParameter("status"));

            IngredientDAO dao = new IngredientDAO();
            boolean success = dao.updateIngredient(
                    ingredientID, ingredientName, unit, quantityInStock, status
            );

            if (success) {
                response.sendRedirect(request.getContextPath() + "/manager/ingredients");
            } else {
                response.sendRedirect(request.getContextPath() + "/manager/ingredient-edit?id=" + ingredientID);
            }

        } catch (Exception e) {
            response.sendRedirect(request.getContextPath() + "/manager/ingredients");
        }
    }
}
