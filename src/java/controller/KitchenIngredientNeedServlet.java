package controller;

import dal.KitchenDAO;
import java.io.IOException;
import java.sql.Date;
import java.time.LocalDate;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.IngredientNeed;

@WebServlet(name = "KitchenIngredientNeedServlet", urlPatterns = {"/kitchen/ingredient-needs"})
public class KitchenIngredientNeedServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String dateRaw = request.getParameter("date");
        Date needDate;

        if (dateRaw == null || dateRaw.trim().isEmpty()) {
            needDate = Date.valueOf(LocalDate.now());
        } else {
            needDate = Date.valueOf(dateRaw);
        }

        KitchenDAO dao = new KitchenDAO();
        List<IngredientNeed> ingredientNeeds = dao.getIngredientNeedsByDate(needDate);

        request.setAttribute("needDate", needDate);
        request.setAttribute("ingredientNeeds", ingredientNeeds);
        request.getRequestDispatcher("/kitchen/ingredient-needs.jsp").forward(request, response);
    }
}
