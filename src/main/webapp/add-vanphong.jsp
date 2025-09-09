<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Thêm mới Mặt bằng</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>
<body class="container mt-4">

<h2 class="mb-4 text-center">Thêm mới Mặt bằng</h2>

<form action="vanphong" method="post" class="row g-3">
    <input type="hidden" name="action" value="create"/>
    <div class="col-md-6">
        <label class="form-label">Mã mặt bằng</label>
        <input type="text" class="form-control" name="maMB" maxlength="20" required>
    </div>

    <div class="col-md-4">
        <label class="form-label">Diện tích (m²)</label>
        <input type="number" class="form-control" name="dienTich" min="20" required>
    </div>

    <div class="col-md-4">
        <label class="form-label">Trạng thái</label>
        <select class="form-select" name="trangThai" required>
            <option value="Trống">Trống</option>
            <option value="Hạ tầng">Hạ tầng</option>
            <option value="Đầy đủ">Đầy đủ</option>
        </select>
    </div>

    <div class="col-md-4">
        <label class="form-label">Tầng</label>
        <input type="number" class="form-control" required>
    </div>

    <div class="col-md-6">
        <label class="form-label">Loại văn phòng</label>
        <select class="form-select" name="loaiVanPhong" required>
            <option value="Văn phòng chia sẻ">Văn phòng chia sẻ</option>
            <option value="Văn phòng trọn gói">Văn phòng trọn gói</option>
        </select>
    </div>

    <div class="col-md-6">
        <label class="form-label">Giá cho thuê (VNĐ)</label>
        <input type="number" class="form-control" name="giaChoThue" min="1000000" required>
    </div>

    <div class="col-md-6">
        <label class="form-label">Ngày bắt đầu</label>
        <input type="date" class="form-control" name="ngayBatDau" required>
    </div>

    <div class="col-md-6">
        <label class="form-label">Ngày kết thúc</label>
        <input type="date" class="form-control" name="ngayKetThuc" required>
    </div>

    <div class="col-12 d-flex justify-content-between">
        <button type="submit">Lưu</button>
        <a href="vanphong">Quay lại</a>
    </div>
</form>

</body>
</html>
