package controller;

import dal.DishDAO;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Dish;

@WebServlet(name = "DishEditServlet", urlPatterns = {"/manager/dish-edit"})
public class DishEditServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int dishID = Integer.parseInt(request.getParameter("id"));

            DishDAO dao = new DishDAO();
            Dish dish = dao.getDishByID(dishID);

            if (dish == null) {
                response.sendRedirect(request.getContextPath() + "/manager/dishes");
                return;
            }

            request.setAttribute("dish", dish);
            request.getRequestDispatcher("/manager/dish-edit.jsp").forward(request, response);

        } catch (Exception e) {
            response.sendRedirect(request.getContextPath() + "/manager/dishes");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        try {
            int dishID = Integer.parseInt(request.getParameter("dishID"));
            String dishName = request.getParameter("dishName");
            String description = request.getParameter("description");
            boolean status = Boolean.parseBoolean(request.getParameter("status"));

            DishDAO dao = new DishDAO();
            boolean success = dao.updateDish(dishID, dishName, description, status);

            if (success) {
                response.sendRedirect(request.getContextPath() + "/manager/dishes");
            } else {
                response.sendRedirect(request.getContextPath() + "/manager/dish-edit?id=" + dishID);
            }

        } catch (Exception e) {
            response.sendRedirect(request.getContextPath() + "/manager/dishes");
        }
    }
}
