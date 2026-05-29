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
import model.MealCount;

@WebServlet(name = "KitchenMealCountServlet", urlPatterns = {"/kitchen/meal-count"})
public class KitchenMealCountServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String dateRaw = request.getParameter("date");
        Date mealDate;

        if (dateRaw == null || dateRaw.trim().isEmpty()) {
            mealDate = Date.valueOf(LocalDate.now());
        } else {
            mealDate = Date.valueOf(dateRaw);
        }

        KitchenDAO dao = new KitchenDAO();
        List<MealCount> mealCounts = dao.getMealCountByDate(mealDate);

        request.setAttribute("mealDate", mealDate);
        request.setAttribute("mealCounts", mealCounts);
        request.getRequestDispatcher("/kitchen/meal-count.jsp").forward(request, response);
    }
}
