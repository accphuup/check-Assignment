<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html><head><title>Xác Thực</title></head>
    <body style="font-family:Arial;display:flex;justify-content:center;margin-top:50px;">
        <div style="border:1px solid #ccc;padding:20px;margin:10px;width:300px;"><h2>Đăng Nhập</h2><p style="color:red;">${errorLogin}</p>
            <form action="login" method="POST"><input type="hidden" name="action" value="login">
                <p><input type="text" name="username" placeholder="Username" required style="width:90%;padding:8px;"></p>
                <p><input type="password" name="password" placeholder="Password" required style="width:90%;padding:8px;"></p><button type="submit" style="width:96%;padding:10px;">Đăng Nhập</button></form></div>
        <div style="border:1px solid #ccc;padding:20px;margin:10px;width:300px;"><h2>Đăng Ký</h2><p style="color:green;">${msgReg}</p><p style="color:red;">${errorReg}</p>
            <form action="login" method="POST"><input type="hidden" name="action" value="register">
                <p><input type="text" name="username" placeholder="Username mới" required style="width:90%;padding:8px;"></p>
                <p><input type="password" name="password" placeholder="Mật khẩu" required style="width:90%;padding:8px;"></p>
                <p><input type="text" name="fullname" placeholder="Họ tên" required style="width:90%;padding:8px;"></p>
                <p><input type="email" name="email" placeholder="Email" required style="width:90%;padding:8px;"></p><button type="submit" style="width:96%;padding:10px;">Đăng Ký</button></form></div>
    </body></html>