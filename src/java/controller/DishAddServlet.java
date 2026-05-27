package controller;

import dal.DishDAO;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "DishAddServlet", urlPatterns = {"/manager/dish-add"})
public class DishAddServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/manager/dish-add.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String dishName = request.getParameter("dishName");
        String description = request.getParameter("description");
        boolean status = Boolean.parseBoolean(request.getParameter("status"));

        DishDAO dao = new DishDAO();
        boolean success = dao.addDish(dishName, description, status);

        if (success) {
            response.sendRedirect(request.getContextPath() + "/manager/dishes");
        } else {
            request.setAttribute("error", "Không thể thêm món ăn.");
            request.getRequestDispatcher("/manager/dish-add.jsp").forward(request, response);
        }
    }
}
