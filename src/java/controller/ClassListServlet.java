package controller;

import dal.ClassDAO;
import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.ClassRoom;

@WebServlet(name = "ClassListServlet", urlPatterns = {"/admin/classes"})
public class ClassListServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        ClassDAO dao = new ClassDAO();
        List<ClassRoom> classes = dao.getAllClasses();

        request.setAttribute("classes", classes);
        request.getRequestDispatcher("/admin/class-list.jsp").forward(request, response);
    }
}
