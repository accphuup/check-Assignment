<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<link rel="stylesheet" type="text/css" href="css/style.css">
<!DOCTYPE html>
<html><head><title>Chi tiết</title></head>
    <body style="font-family:Arial;padding:40px;background:#f5f6fa;">
        <div style="display:flex;gap:40px;background:white;padding:30px;max-width:800px;margin:auto;">
            <img src="${product.imageUrl}" width="300" style="object-fit:cover;">
            <div><h2>${product.name}</h2><h3 style="color:red;">${product.price} VNĐ</h3><p>${product.description}</p>
                <form action="cart" method="POST"><input type="hidden" name="action" value="add"><input type="hidden" name="id" value="${product.id}">
                    <p>Size: <c:forEach items="${sizeList}" var="s"><label style="margin-right: 10px;"><input type="radio" name="size" value="${s}" required>${s}</label></c:forEach></p>
                    <p>SL: <input type="number" name="quantity" value="1" min="1"></p><button type="submit" style="padding:10px;background:green;color:white;">THÊM VÀO GIỎ</button></form>
                <br><a href="home">⬅ Về trang chủ</a></div>
        </div>  
    </body></html>