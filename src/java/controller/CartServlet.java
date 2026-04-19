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
import model.CartItem;

/**
 *
 * @author Admin
 */
@WebServlet(name="CartServlet", urlPatterns={"/cart"})
public class CartServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
    if ("remove".equals(request.getParameter("action"))) {
            List<CartItem> cart = (List<CartItem>) request.getSession().getAttribute("cart");
            if(cart != null) {
                int id = Integer.parseInt(request.getParameter("id"));
                String size = request.getParameter("size");
                cart.removeIf(i -> i.getProduct().getId() == id && i.getSize().equals(size));
            }
        }
        request.getRequestDispatcher("cart.jsp").forward(request, response);
    } 

   
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
      List<CartItem> cart = (List<CartItem>) request.getSession().getAttribute("cart"); 
        if(cart == null) cart = new ArrayList<>();
        
        String action = request.getParameter("action"); 
        int id = Integer.parseInt(request.getParameter("id")); 
        String size = request.getParameter("size"); 
        int qty = Integer.parseInt(request.getParameter("quantity"));
        
        if("add".equals(action)){
            boolean exists = false; 
            for(CartItem i : cart) {
                if(i.getProduct().getId() == id && i.getSize().equals(size)){ 
                    i.setQuantity(i.getQuantity() + qty); 
                    exists = true; 
                    break; 
                }
            }
            if(!exists) cart.add(new CartItem(new ProductDAO().getProductById(id), qty, size));
        } else if("update".equals(action)){
            for(CartItem i : cart) {
                if(i.getProduct().getId() == id && i.getSize().equals(size)){ 
                    i.setQuantity(qty); 
                    break; 
                }
            }
        }
        request.getSession().setAttribute("cart", cart); 
        response.sendRedirect("cart");
    }

    
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
