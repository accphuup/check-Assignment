/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */

package controller;

import dal.UserDAO;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.User;

/**
 *
 * @author Admin
 */
@WebServlet(name="LoginServlet", urlPatterns={"/login"})
public class LoginServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
    request.getRequestDispatcher("login.jsp").forward(request, response);
    } 

   
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
      request.setCharacterEncoding("UTF-8"); // Xử lý lỗi font tiếng Việt
        String action = request.getParameter("action");
        UserDAO dao = new UserDAO();

        // Xử lý luồng Đăng nhập
        if ("login".equals(action)) {
            User acc = dao.checkLogin(request.getParameter("username"), request.getParameter("password"));
            if (acc != null) {
                // Đăng nhập thành công -> Lưu session
                request.getSession().setAttribute("currentUser", acc);
                // Kiểm tra quyền: Nếu là ADMIN thì sang trang admin, còn lại về home
                response.sendRedirect(acc.getRole().getName().equals("ADMIN") ? "admin" : "home");
            } else {
                // Thất bại -> Báo lỗi
                request.setAttribute("errorLogin", "Sai tài khoản hoặc mật khẩu!");
                request.getRequestDispatcher("login.jsp").forward(request, response);
            }
        } 
        // Xử lý luồng Đăng ký
        else if ("register".equals(action)) {
            User u = new User();
            u.setUsername(request.getParameter("username"));
            u.setPassword(request.getParameter("password"));
            u.setFullname(request.getParameter("fullname"));
            u.setEmail(request.getParameter("email"));
            
            if (dao.register(u)) {
                request.setAttribute("msgReg", "Đăng ký thành công! Vui lòng đăng nhập lại.");
            } else {
                request.setAttribute("errorReg", "Tên đăng nhập đã tồn tại!");
            }
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }

    
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
