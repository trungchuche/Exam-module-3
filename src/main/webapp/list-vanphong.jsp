<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Danh sách Mặt bằng</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>
<body class="container mt-4">

<h2 class="mb-4 text-center">Danh sách Mặt bằng</h2>

<!--    Form tìm kiếm -->
<form action="vanphong" method="get" class="row g-3 mb-4">
    <input type="hidden" name="action" value="search"/>
    <div>
        <label class="form-label">Loại văn qhòng</label>
        <select class="form-select" name="loaiVanPhong">
            <option value="">-- Tất cả --</option>
            <option value="Văn phòng chia sẻ">Văn phòng chia sẻ</option>
            <option value="Văn phòng trọn gói">Văn phòng trọn gói</option>
        </select>
    </div>
    <div>
        <label class="form-label">Giá nhỏ hơn</label>
        <input type="number" class="form-control" name="gia" placeholder="VD: 10000000">
    </div>
    <div>
        <label class="form-label">Tầng</label>
        <input type="number" class="form-control" name="tang">
    </div>
    <div class="col-md-2 d-flex align-items-end">
        <button type="submit">Tìm kiếm</button>
    </div>
    <div class="col-md-2 d-flex align-items-end">
        <a href="add-vanphong.jsp">+ Thêm mới</a>
    </div>
</form>

<!--    Bảng danh sách -->
<table class="table table-bordered">
    <thead>
    <tr>
        <th>Mã MB</th>
        <th>Diện tích</th>
        <th>Trạng thái</th>
        <th>Tầng</th>
        <th>Loại VP</th>
        <th>Giá thuê</th>
        <th>Ngày bắt đầu</th>
        <th>Ngày kết thúc</th>
        <th>Thao tác</th>
    </tr>
    </thead>
    <tbody>
<%--    hiển thị toàn bộ dữ liệu trong db--%>
    <c:forEach var="vp" items="${list}">
        <tr>
            <td>${vp.maMB}</td>
            <td>${vp.dienTich} m²</td>
            <td>${vp.trangThai}</td>
            <td>${vp.tang}</td>
            <td>${vp.loaiVanPhong}</td>
            <td>${vp.giaChoThue}</td>
            <td>${vp.ngayBatDau}</td>
            <td>${vp.ngayKetThuc}</td>
            <td>
                <a href="vanphong?action=delete&maMB=${vp.maMB}"
                   onclick="return confirm('Bạn có chắc muốn xóa mặt bằng với mã ${vp.maMB} không?')">
                    Xóa
                </a>
            </td>
        </tr>
    </c:forEach>
    </tbody>
</table>

</body>
</html>
