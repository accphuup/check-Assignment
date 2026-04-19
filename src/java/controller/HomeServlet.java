/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import dal.ProductDAO;
import java.io.IOException;

/**
 *
 * @author Admin
 */
@WebServlet(name = "HomeServlet", urlPatterns = {"/home"})
public class HomeServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String kw = request.getParameter("txtSearch"),
                color = request.getParameter("color"),
                sort = request.getParameter("sort"),
                pageStr = request.getParameter("page");
        ProductDAO dao = new ProductDAO();
        if ((kw == null || kw.isEmpty()) && (color == null || color.isEmpty()) && (sort == null || sort.isEmpty()) && (pageStr == null)) {
            request.setAttribute("featuredList", dao.getFeaturedProducts());
            request.setAttribute("newList", dao.getNewProducts());
            request.setAttribute("bestSellerList", dao.getBestSellingProducts());
            request.setAttribute("isDefaultHome", true);
        } else {
            int page = (pageStr != null) ? Integer.parseInt(pageStr) : 1;
            int pageSize = 8;
            request.setAttribute("listP", dao.getProductsAdvanced(kw, color, sort, page, pageSize));
            request.setAttribute("endPage", (int) Math.ceil((double) dao.countTotalProducts(kw, color) / pageSize));
            request.setAttribute("currentPage", page);
            request.setAttribute("txtSearch", kw);
            request.setAttribute("currentColor", color);
            request.setAttribute("currentSort", sort);
            request.setAttribute("isDefaultHome", false);
        }
        request.getRequestDispatcher("index.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
