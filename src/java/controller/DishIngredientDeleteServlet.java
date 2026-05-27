package controller;

import dal.DishIngredientDAO;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "DishIngredientDeleteServlet", urlPatterns = {"/manager/dish-ingredient-delete"})
public class DishIngredientDeleteServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int dishIngredientID = Integer.parseInt(request.getParameter("id"));

            DishIngredientDAO dao = new DishIngredientDAO();
            dao.deleteDishIngredient(dishIngredientID);

        } catch (Exception e) {
            System.out.println("Delete dish ingredient error: " + e.getMessage());
        }

        response.sendRedirect(request.getContextPath() + "/manager/dish-ingredients");
    }
}