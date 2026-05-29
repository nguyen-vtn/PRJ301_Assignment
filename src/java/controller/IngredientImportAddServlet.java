package controller;

import dal.IngredientImportDAO;
import dal.SystemLogDAO;
import java.io.IOException;
import java.sql.Date;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.Ingredient;
import model.User;

@WebServlet(name = "IngredientImportAddServlet", urlPatterns = {"/manager/ingredient-import-add"})
public class IngredientImportAddServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        IngredientImportDAO dao = new IngredientImportDAO();
        List<Ingredient> ingredients = dao.getActiveIngredients();

        request.setAttribute("ingredients", ingredients);
        request.getRequestDispatcher("/manager/ingredient-import-add.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        try {
            HttpSession session = request.getSession();
            User user = (User) session.getAttribute("user");

            if (user == null) {
                response.sendRedirect(request.getContextPath() + "/login");
                return;
            }

            Date importDate = Date.valueOf(request.getParameter("importDate"));
            int ingredientID = Integer.parseInt(request.getParameter("ingredientID"));
            double quantity = Double.parseDouble(request.getParameter("quantity"));
            double unitPrice = Double.parseDouble(request.getParameter("unitPrice"));
            String supplierName = request.getParameter("supplierName");
            String note = request.getParameter("note");

            IngredientImportDAO dao = new IngredientImportDAO();

            boolean success = dao.addImport(
                    importDate,
                    ingredientID,
                    quantity,
                    unitPrice,
                    supplierName,
                    note,
                    user.getUserID()
            );

            if (success) {
                SystemLogDAO logDAO = new SystemLogDAO();

                logDAO.addLog(
                        user.getUserID(),
                        "IMPORT_INGREDIENT",
                        "IngredientImports",
                        ingredientID,
                        "Manager nhập nguyên liệu ID = " + ingredientID
                        + ", số lượng = " + quantity
                        + ", đơn giá = " + unitPrice
                );

                response.sendRedirect(request.getContextPath() + "/manager/ingredient-imports");
            } else {
                request.setAttribute("ingredients", dao.getActiveIngredients());
                request.setAttribute("error", "Không thể nhập nguyên liệu.");
                request.getRequestDispatcher("/manager/ingredient-import-add.jsp").forward(request, response);
            }

        } catch (Exception e) {
            System.out.println("Ingredient import add servlet error: " + e.getMessage());

            IngredientImportDAO dao = new IngredientImportDAO();
            request.setAttribute("ingredients", dao.getActiveIngredients());
            request.setAttribute("error", "Dữ liệu không hợp lệ.");
            request.getRequestDispatcher("/manager/ingredient-import-add.jsp").forward(request, response);
        }
    }
}
