<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<link rel="stylesheet" type="text/css" href="css/style.css">
<!DOCTYPE html>
<html><head><title>Giỏ hàng</title></head>
    <body style="font-family:Arial;padding:20px;">
        <h2>Giỏ Hàng Của Bạn</h2><c:set var="total" value="0"/>
        <table border="1" cellpadding="10" cellspacing="0" style="width:100%;text-align:center;">
            <tr><th>Sản phẩm</th><th>Size</th><th>Giá</th><th>SL</th><th>Tổng</th><th>Hành động</th></tr>
                    <c:forEach items="${sessionScope.cart}" var="c">
                <tr><td>${c.product.name}</td><td>${c.size}</td><td>${c.product.price}</td>
                    <td><form action="cart" method="POST"><input type="hidden" name="action" value="update"><input type="hidden" name="id" value="${c.product.id}"><input type="hidden" name="size" value="${c.size}"><input type="number" name="quantity" value="${c.quantity}"><button type="submit">Cập nhật</button></form></td>
                    <td>${c.getTotal()}</td><td><a href="cart?action=remove&id=${c.product.id}&size=${c.size}" style="color:red;">Xóa</a></td></tr>
                    <c:set var="total" value="${total + c.getTotal()}"/>
                </c:forEach>
        </table><h3 style="color:red;">Tổng cộng: ${total} VNĐ</h3><a href="home">Tiếp tục mua</a>
    </body></html>