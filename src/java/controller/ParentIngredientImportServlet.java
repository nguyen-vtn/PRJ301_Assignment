package controller;

import dal.ParentIngredientImportDAO;
import java.io.IOException;
import java.sql.Date;
import java.time.LocalDate;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.IngredientImport;
import model.User;

@WebServlet(name = "ParentIngredientImportServlet", urlPatterns = {"/parent/ingredient-imports"})
public class ParentIngredientImportServlet extends HttpServlet {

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

        LocalDate today = LocalDate.now();
        Date fromDate;
        Date toDate;

        if (fromRaw != null && !fromRaw.trim().isEmpty()
                && toRaw != null && !toRaw.trim().isEmpty()) {
            fromDate = Date.valueOf(fromRaw);
            toDate = Date.valueOf(toRaw);
        } else {
            fromDate = Date.valueOf(today.minusDays(7));
            toDate = Date.valueOf(today);
        }

        ParentIngredientImportDAO dao = new ParentIngredientImportDAO();
        List<IngredientImport> imports = dao.getImportsByDateRange(fromDate, toDate);

        request.setAttribute("imports", imports);
        request.setAttribute("fromDate", fromDate);
        request.setAttribute("toDate", toDate);

        request.getRequestDispatcher("/parent/ingredient-imports.jsp").forward(request, response);
    }
}
