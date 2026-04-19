/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import dal.ProductDAO;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.ArrayList;
import java.util.List;
import model.Product;

/**
 *
 * @author Admin
 */
@WebServlet(name = "DetailServlet", urlPatterns = {"/detail"})
public class DetailServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        ProductDAO dao = new ProductDAO();
        Product p = dao.getProductById(id);

        // Tách chuỗi Size gửi qua JSP
        List<String> sizeList = new ArrayList<>();
        if (p != null && p.getAvailableSizes() != null && !p.getAvailableSizes().isEmpty()) {
            for (String s : p.getAvailableSizes().split(",")) {
                sizeList.add(s.trim());
            }
        }

        request.setAttribute("sizeList", sizeList);
        request.setAttribute("product", p);
        request.setAttribute("similarList", dao.getSimilarProducts(p.getCategory().getId(), id));
        request.getRequestDispatcher("detail.jsp").forward(request, response);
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
