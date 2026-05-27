package controller;

import dal.IngredientDAO;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "IngredientStatusServlet", urlPatterns = {"/manager/ingredient-status"})
public class IngredientStatusServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int ingredientID = Integer.parseInt(request.getParameter("id"));
            boolean status = Boolean.parseBoolean(request.getParameter("status"));

            IngredientDAO dao = new IngredientDAO();
            dao.updateIngredientStatus(ingredientID, status);

        } catch (Exception e) {
            System.out.println("Change ingredient status error: " + e.getMessage());
        }

        response.sendRedirect(request.getContextPath() + "/manager/ingredients");
    }
}
