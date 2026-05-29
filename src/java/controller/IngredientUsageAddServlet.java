package controller;

import dal.IngredientImportDAO;
import dal.IngredientUsageDAO;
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

@WebServlet(name = "IngredientUsageAddServlet", urlPatterns = {"/kitchen/ingredient-usage-add"})
public class IngredientUsageAddServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        IngredientImportDAO ingredientDAO = new IngredientImportDAO();
        List<Ingredient> ingredients = ingredientDAO.getActiveIngredients();

        request.setAttribute("ingredients", ingredients);
        request.getRequestDispatcher("/kitchen/ingredient-usage-add.jsp").forward(request, response);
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

            Date usageDate = Date.valueOf(request.getParameter("usageDate"));
            int ingredientID = Integer.parseInt(request.getParameter("ingredientID"));
            double quantityUsed = Double.parseDouble(request.getParameter("quantityUsed"));
            String note = request.getParameter("note");

            IngredientUsageDAO usageDAO = new IngredientUsageDAO();

            int result = usageDAO.addUsage(
                    usageDate,
                    ingredientID,
                    quantityUsed,
                    note,
                    user.getUserID()
            );

            if (result == 1) {
                SystemLogDAO logDAO = new SystemLogDAO();
                logDAO.addLog(
                        user.getUserID(),
                        "USE_INGREDIENT",
                        "IngredientUsages",
                        ingredientID,
                        "Kitchen cập nhật dùng nguyên liệu ID = " + ingredientID
                        + ", số lượng = " + quantityUsed
                );

                response.sendRedirect(request.getContextPath() + "/kitchen/ingredient-usages");
                return;
            }

            IngredientImportDAO ingredientDAO = new IngredientImportDAO();
            request.setAttribute("ingredients", ingredientDAO.getActiveIngredients());

            if (result == -1) {
                request.setAttribute("error", "Tồn kho không đủ để sử dụng số lượng này.");
            } else if (result == -2) {
                request.setAttribute("error", "Không tìm thấy nguyên liệu trong kho.");
            } else if (result == -3) {
                request.setAttribute("error", "Số lượng sử dụng phải lớn hơn 0.");
            } else {
                request.setAttribute("error", "Không thể cập nhật nguyên liệu đã dùng. Kiểm tra Output NetBeans để xem lỗi SQL.");
            }

            request.getRequestDispatcher("/kitchen/ingredient-usage-add.jsp").forward(request, response);

        } catch (Exception e) {
            System.out.println("Ingredient usage add servlet error: " + e.getMessage());

            IngredientImportDAO ingredientDAO = new IngredientImportDAO();
            request.setAttribute("ingredients", ingredientDAO.getActiveIngredients());
            request.setAttribute("error", "Dữ liệu không hợp lệ. Kiểm tra ngày và số lượng nhập vào.");
            request.getRequestDispatcher("/kitchen/ingredient-usage-add.jsp").forward(request, response);
        }
    }
}
