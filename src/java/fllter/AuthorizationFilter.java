/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fllter;

import java.io.IOException;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.User;

/**
 *
 * @author VuongNguyen
 */
@WebFilter(filterName = "AuthorizationFilter", urlPatterns = {
    "/admin/*",
    "/manager/*",
    "/teacher/*",
    "/parent/*",
    "/kitchen/*"
})
public class AuthorizationFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;

        HttpSession session = req.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            res.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        User user = (User) session.getAttribute("user");
        String role = user.getRoleName();
        String uri = req.getRequestURI();

        boolean allowed = false;

        if (uri.contains(req.getContextPath() + "/admin/") && "Admin".equals(role)) {
            allowed = true;
        } else if (uri.contains(req.getContextPath() + "/manager/") && "Manager".equals(role)) {
            allowed = true;
        } else if (uri.contains(req.getContextPath() + "/teacher/") && "Teacher".equals(role)) {
            allowed = true;
        } else if (uri.contains(req.getContextPath() + "/parent/") && "Parent".equals(role)) {
            allowed = true;
        } else if (uri.contains(req.getContextPath() + "/kitchen/") && "KitchenStaff".equals(role)) {
            allowed = true;
        }

        if (!allowed) {
            res.sendRedirect(req.getContextPath() + "/access-denied.jsp");
            return;
        }

        chain.doFilter(request, response);
    }

    @Override
    public void destroy() {
    }
}
