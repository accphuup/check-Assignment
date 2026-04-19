/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */

package controller;

import dal.AdminDAO;
import dal.ProductDAO;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Product;
import model.User;

/**
 *
 * @author Admin
 */
@WebServlet(name="AdminServlet", urlPatterns={"/admin"})
public class AdminServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
    User u = (User) request.getSession().getAttribute("currentUser"); 
        if(u == null || !u.getRole().getName().equals("ADMIN")) { 
            response.sendRedirect("login"); 
            return; 
        }
        
        String action = request.getParameter("action"); 
        AdminDAO dao = new AdminDAO();
        
        if("delete".equals(action)) { 
            dao.deleteProduct(Integer.parseInt(request.getParameter("id"))); 
            response.sendRedirect("admin"); 
        }
        else if("add".equals(action)) {
            request.getRequestDispatcher("product.jsp").forward(request, response);
        }
        else if("edit".equals(action)) { 
            request.setAttribute("product", new ProductDAO().getProductById(Integer.parseInt(request.getParameter("id")))); 
            request.getRequestDispatcher("product.jsp").forward(request, response); 
        }
        else { 
            Object[] s = dao.getStatistics(); 
            request.setAttribute("totalProducts", s[0]); 
            request.setAttribute("totalSold", s[1]); 
            request.setAttribute("avgPrice", s[2]); 
            request.setAttribute("productList", dao.getAllProducts()); 
            request.getRequestDispatcher("admin.jsp").forward(request, response);
        }
    } 

   
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
      if("save".equals(request.getParameter("action"))) {
            Product p = new Product(); 
            p.setId(Integer.parseInt(request.getParameter("id"))); 
            p.setName(request.getParameter("name")); 
            p.setPrice(Double.parseDouble(request.getParameter("price"))); 
            p.setImageUrl(request.getParameter("imageUrl")); 
            p.setTargetGender(request.getParameter("targetGender")); 
            p.setAvailableSizes(request.getParameter("availableSizes")); 
            p.setColor(request.getParameter("color")); 
            p.setisFeatured(Boolean.parseBoolean(request.getParameter("isFeatured")));
            model.Category c = new model.Category(); 
            c.setId(Integer.parseInt(request.getParameter("category_id"))); 
            p.setCategory(c);
            
            new AdminDAO().saveProduct(p); 
            response.sendRedirect("admin");
        }
    }

    
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
