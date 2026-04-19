<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<link rel="stylesheet" type="text/css" href="css/style.css">
<!DOCTYPE html>
<html><head><title>Trang Chủ</title>
        <style>
            body{
                font-family:Arial;
                background:#f5f6fa;
                margin:0;
            }
            .header{
                background:#2c3e50;
                color:white;
                padding:15px;
                display:flex;
                justify-content:space-between;
            }
            .search-bar{
                margin:20px;
                display:flex;
                justify-content:center;
                gap:10px;
            }
            .search-bar input,.search-bar select,.search-bar button{
                padding:10px;
                border-radius:4px;
            }
            .container{
                max-width:1200px;
                margin:auto;
                display:flex;
                flex-wrap:wrap;
                gap:20px;
            }
            .product-card{
                background:white;
                width:220px;
                text-align:center;
                border-radius:8px;
                padding-bottom:15px;
                box-shadow:0 2px 5px rgba(0,0,0,0.1);
            }
            .product-card img{
                width:100%;
                height:220px;
                object-fit:cover;
            }
            .btn-detail{
                background:#3498db;
                color:white;
                padding:8px;
                text-decoration:none;
                border-radius:4px;
            }
            .section-title{
                width:100%;
                border-left:5px solid #e74c3c;
                padding-left:10px;
            }
        </style></head>
    <body>
        <div class="header"><h2>FASHION STORE</h2><div><a href="cart" style="color:white;margin-right:15px;">🛒 Giỏ hàng</a>
                <c:choose><c:when test="${not empty sessionScope.currentUser}"><span>Chào, ${sessionScope.currentUser.fullname} | </span>
                        <c:if test="${sessionScope.currentUser.role.name == 'ADMIN'}"><a href="admin" style="color:gold;">Admin</a> | </c:if><a href="logout" style="color:#e74c3c;">Đăng xuất</a>
                    </c:when><c:otherwise><a href="login.jsp" style="color:white;">Đăng Nhập</a></c:otherwise></c:choose></div></div>

                <div class="search-bar"><form action="home" method="GET" style="display:flex;gap:10px;"><input type="text" name="txtSearch" value="${txtSearch}" placeholder="Tìm tên..."><select name="color"><option value="">Tất cả màu</option><option value="Đen">Đen</option><option value="Trắng">Trắng</option></select><select name="sort"><option value="">Mặc định</option><option value="price_asc">Giá tăng</option><option value="price_desc">Giá giảm</option></select><button type="submit">Lọc</button></form></div>

        <div class="container">
            <c:choose><c:when test="${isDefaultHome}">
                    <h3 class="section-title">🔥 SẢN PHẨM NỔI BẬT</h3>
                    <c:forEach items="${featuredList}" var="o"><div class="product-card"><img src="${o.imageUrl}"><h4>${o.name}</h4><div style="color:red;font-weight:bold;">${o.price}đ</div><a href="detail?id=${o.id}" class="btn-detail">Xem</a></div></c:forEach>
                        <h3 class="section-title">🆕 HÀNG MỚI VỀ</h3>
                    <c:forEach items="${newList}" var="o"><div class="product-card"><img src="${o.imageUrl}"><h4>${o.name}</h4><div style="color:red;font-weight:bold;">${o.price}đ</div><a href="detail?id=${o.id}" class="btn-detail">Xem</a></div></c:forEach>
                        </c:when><c:otherwise>
                    <h3 class="section-title">KẾT QUẢ TÌM KIẾM</h3>
                    <c:forEach items="${listP}" var="o"><div class="product-card"><img src="${o.imageUrl}"><h4>${o.name}</h4><div style="color:red;font-weight:bold;">${o.price}đ</div><a href="detail?id=${o.id}" class="btn-detail">Xem</a></div></c:forEach>
                    <div style="width:100%;text-align:center;margin:20px 0;"><c:forEach begin="1" end="${endPage}" var="i"><a href="home?page=${i}&txtSearch=${txtSearch}&color=${currentColor}&sort=${currentSort}" style="padding:5px 10px;border:1px solid #ccc;">${i}</a></c:forEach></div>
                    </c:otherwise></c:choose>
        </div>
    </body></html>