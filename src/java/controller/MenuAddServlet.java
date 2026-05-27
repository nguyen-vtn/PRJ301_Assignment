package controller;

import dal.LevelDAO;
import dal.MenuDAO;
import java.io.IOException;
import java.sql.Date;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.Level;
import model.User;

@WebServlet(name = "MenuAddServlet", urlPatterns = {"/manager/menu-add"})
public class MenuAddServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        LevelDAO levelDAO = new LevelDAO();
        List<Level> levels = levelDAO.getAllLevels();

        request.setAttribute("levels", levels);
        request.getRequestDispatcher("/manager/menu-add.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        try {
            int levelID = Integer.parseInt(request.getParameter("levelID"));
            Date weekStartDate = Date.valueOf(request.getParameter("weekStartDate"));
            Date weekEndDate = Date.valueOf(request.getParameter("weekEndDate"));
            boolean status = Boolean.parseBoolean(request.getParameter("status"));

            HttpSession session = request.getSession();
            User user = (User) session.getAttribute("user");

            int createdBy = user.getUserID();

            MenuDAO dao = new MenuDAO();
            boolean success = dao.addMenu(levelID, weekStartDate, weekEndDate, createdBy, status);

            if (success) {
                response.sendRedirect(request.getContextPath() + "/manager/menus");
            } else {
                LevelDAO levelDAO = new LevelDAO();
                request.setAttribute("levels", levelDAO.getAllLevels());
                request.setAttribute("error", "Không thể tạo menu.");
                request.getRequestDispatcher("/manager/menu-add.jsp").forward(request, response);
            }

        } catch (Exception e) {
            LevelDAO levelDAO = new LevelDAO();
            request.setAttribute("levels", levelDAO.getAllLevels());
            request.setAttribute("error", "Dữ liệu không hợp lệ.");
            request.getRequestDispatcher("/manager/menu-add.jsp").forward(request, response);
        }
    }
}
