package controller;

import dal.MenuDetailDAO;
import dal.StudentDAO;
import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.MenuDetail;
import model.Student;
import model.User;

@WebServlet(name = "ParentMenuServlet", urlPatterns = {"/parent/menu"})
public class ParentMenuServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            HttpSession session = request.getSession();
            User parent = (User) session.getAttribute("user");

            if (parent == null) {
                response.sendRedirect(request.getContextPath() + "/login");
                return;
            }

            int studentID = Integer.parseInt(request.getParameter("studentID"));

            StudentDAO studentDAO = new StudentDAO();
            List<Student> children = studentDAO.getStudentsByParentID(parent.getUserID());

            boolean isMyChild = false;
            Student selectedStudent = null;

            for (Student s : children) {
                if (s.getStudentID() == studentID) {
                    isMyChild = true;
                    selectedStudent = s;
                    break;
                }
            }

            if (!isMyChild) {
                response.sendRedirect(request.getContextPath() + "/parent/children");
                return;
            }

            MenuDetailDAO menuDAO = new MenuDetailDAO();
            List<MenuDetail> menuDetails = menuDAO.getMenuDetailsByStudentID(studentID);

            request.setAttribute("student", selectedStudent);
            request.setAttribute("menuDetails", menuDetails);
            request.getRequestDispatcher("/parent/menu.jsp").forward(request, response);

        } catch (Exception e) {
            response.sendRedirect(request.getContextPath() + "/parent/children");
        }
    }
}
