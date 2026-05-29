package controller;

import dal.IngredientUsageDAO;
import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.IngredientUsage;

@WebServlet(name = "IngredientUsageListServlet", urlPatterns = {"/kitchen/ingredient-usages"})
public class IngredientUsageListServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        IngredientUsageDAO dao = new IngredientUsageDAO();
        List<IngredientUsage> usages = dao.getAllUsages();

        request.setAttribute("usages", usages);
        request.getRequestDispatcher("/kitchen/ingredient-usage-list.jsp").forward(request, response);
    }
}
