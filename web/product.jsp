<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html><head><title>Form SP</title></head>
<body style="font-family:Arial;padding:20px;">
    <h2>${product!=null ? 'Sửa Sản Phẩm' : 'Thêm Sản Phẩm Mới'}</h2>
    <form action="admin" method="POST"><input type="hidden" name="action" value="save"><input type="hidden" name="id" value="${product!=null ? product.id : '0'}">
        <p>Tên SP: <input type="text" name="name" value="${product.name}" required style="width:300px;"></p>
        <p>Giá: <input type="number" name="price" value="${product.price}" required style="width:300px;"></p>
        <p>Ảnh URL: <input type="text" name="imageUrl" value="${product.imageUrl}" style="width:300px;"></p>
        <p>Đối tượng: <input type="text" name="targetGender" value="${product.targetGender}" placeholder="Nam, Nữ" style="width:300px;"></p>
        <p>Sizes: <input type="text" name="availableSizes" value="${product.availableSizes}" placeholder="S, M, L" style="width:300px;"></p>
        <p>Màu sắc: <input type="text" name="color" value="${product.color}" style="width:300px;"></p>
        <p>Nổi bật: <select name="isFeatured"><option value="true" ${product.isFeatured?'selected':''}>Có</option><option value="false" ${!product.isFeatured?'selected':''}>Không</option></select></p>
        <p>Mã Danh Mục (1-4): <input type="number" name="category_id" value="${product!=null ? product.category.id : '1'}" required style="width:300px;"></p>
        <button type="submit" style="padding:10px 20px;background:blue;color:white;">Lưu</button>
    </form>
</body></html>