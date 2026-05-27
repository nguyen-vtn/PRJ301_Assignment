package controller;

import dal.IngredientDAO;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "IngredientAddServlet", urlPatterns = {"/manager/ingredient-add"})
public class IngredientAddServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/manager/ingredient-add.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String ingredientName = request.getParameter("ingredientName");
        String unit = request.getParameter("unit");
        double quantityInStock = Double.parseDouble(request.getParameter("quantityInStock"));
        boolean status = Boolean.parseBoolean(request.getParameter("status"));

        IngredientDAO dao = new IngredientDAO();
        boolean success = dao.addIngredient(ingredientName, unit, quantityInStock, status);

        if (success) {
            response.sendRedirect(request.getContextPath() + "/manager/ingredients");
        } else {
            request.setAttribute("error", "Không thể thêm nguyên liệu.");
            request.getRequestDispatcher("/manager/ingredient-add.jsp").forward(request, response);
        }
    }
}
