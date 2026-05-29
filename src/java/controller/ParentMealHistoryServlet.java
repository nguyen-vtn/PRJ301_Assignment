package controller;

import dal.ParentMealHistoryDAO;
import java.io.IOException;
import java.sql.Date;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.ChildMealHistory;
import model.User;

@WebServlet(name = "ParentMealHistoryServlet", urlPatterns = {"/parent/meal-history"})
public class ParentMealHistoryServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        User parent = (User) session.getAttribute("user");

        if (parent == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        String fromRaw = request.getParameter("fromDate");
        String toRaw = request.getParameter("toDate");

        ParentMealHistoryDAO dao = new ParentMealHistoryDAO();
        List<ChildMealHistory> histories;

        if (fromRaw != null && !fromRaw.trim().isEmpty()
                && toRaw != null && !toRaw.trim().isEmpty()) {
            Date fromDate = Date.valueOf(fromRaw);
            Date toDate = Date.valueOf(toRaw);

            histories = dao.getMealHistoryByParentIDAndDate(parent.getUserID(), fromDate, toDate);

            request.setAttribute("fromDate", fromDate);
            request.setAttribute("toDate", toDate);
        } else {
            histories = dao.getMealHistoryByParentID(parent.getUserID());
        }

        request.setAttribute("histories", histories);
        request.getRequestDispatcher("/parent/meal-history.jsp").forward(request, response);
    }
}
