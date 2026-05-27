package controller;

import dal.DishDAO;
import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Dish;

@WebServlet(name = "DishListServlet", urlPatterns = {"/manager/dishes"})
public class DishListServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        DishDAO dao = new DishDAO();
        List<Dish> dishes = dao.getAllDishes();

        request.setAttribute("dishes", dishes);
        request.getRequestDispatcher("/manager/dish-list.jsp").forward(request, response);
    }
}
