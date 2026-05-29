package controller;

import dal.IngredientImportDAO;
import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.IngredientImport;

@WebServlet(name = "IngredientImportListServlet", urlPatterns = {"/manager/ingredient-imports"})
public class IngredientImportListServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        IngredientImportDAO dao = new IngredientImportDAO();
        List<IngredientImport> imports = dao.getAllImports();

        request.setAttribute("imports", imports);
        request.getRequestDispatcher("/manager/ingredient-import-list.jsp").forward(request, response);
    }
}
