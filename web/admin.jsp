<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<link rel="stylesheet" type="text/css" href="css/style.css">

<!DOCTYPE html>
<html><head><title>Admin</title></head>
<body style="font-family:Arial;padding:20px;background:#ecf0f1;">
    <h2>Trang Quản Trị <a href="home" style="font-size:14px;color:blue;">(Về Web)</a></h2>
    <p>Thống kê: Tổng SP: <b>${totalProducts}</b> | Lượt bán: <b>${totalSold}</b> | Giá TB: <b>${avgPrice}đ</b></p>
    <a href="admin?action=add" style="padding:10px;background:green;color:white;text-decoration:none;">+ Thêm SP Mới</a><br><br>
    <table border="1" cellpadding="8" cellspacing="0" style="width:100%;text-align:center;background:white;">
        <tr style="background:#34495e;color:white;"><th>ID</th><th>Tên SP</th><th>Giá</th><th>Thao tác</th></tr>
        <c:forEach items="${productList}" var="p">
        <tr><td>${p.id}</td><td>${p.name}</td><td>${p.price}</td>
            <td><a href="admin?action=edit&id=${p.id}">Sửa</a> | <a href="admin?action=delete&id=${p.id}" style="color:red;">Xóa</a></td></tr>
        </c:forEach>
    </table>
</body></html>