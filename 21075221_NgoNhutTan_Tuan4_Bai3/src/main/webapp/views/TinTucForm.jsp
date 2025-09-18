<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Thêm Tin Tức</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/css/bootstrap.min.css" rel="stylesheet">
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/js/bootstrap.bundle.min.js"></script>
    <style>
        span {
            color: red;
        }
    </style>
    <script>
        function hideAsterisk(inputId) {
            const inputField = document.getElementById(inputId);
            const asterisk = document.getElementById(inputId + 'Asterisk');
            
            inputField.addEventListener('input', function() {
                if (inputField.value.trim() !== '') {
                    asterisk.style.display = 'none'; 
                } else {
                    asterisk.style.display = 'inline';
                }
            });
        }
        window.onload = function() {
            hideAsterisk('maTT');
            hideAsterisk('tieuDe');
            hideAsterisk('lienKet');
            hideAsterisk('noiDung');
            hideAsterisk('danhMuc');
        };
    </script>
</head>
<body class="bg-light">
    <div class="container mt-5">
        <div class="row justify-content-center">
            <div class="col-md-8">
                <div class="card shadow">
                    <div class="card-header bg-primary text-white">
                        <h2 class="mb-0 text-center">Thêm Tin Tức Mới</h2>
                    </div>
                    <div class="card-body">
                        <c:if test="${not empty errors}">
                            <div class="alert text-danger" role="alert">
                                ${errors}
                            </div>
                        </c:if>
                        <form action="${pageContext.request.contextPath}/tinTuc" method="post">
                            <div class="mb-3">
                                <label for="maTT" class="form-label">Mã Tin Tức</label> <span id="maTTAsterisk">*</span>
                                <input type="text" class="form-control" id="maTT" name="maTT">
                            </div>
                            <div class="mb-3">
                                <label for="tieuDe" class="form-label">Tiêu Đề</label> <span id="tieuDeAsterisk">*</span>
                                <input type="text" class="form-control" id="tieuDe" name="tieuDe">
                            </div>
                            <div class="mb-3">
                                <label for="lienKet" class="form-label">Liên Kết</label> <span id="lienKetAsterisk">*</span>
                                <input type="text" class="form-control" id="lienKet" name="lienKet">
                            </div>
                            <div class="mb-3">
                                <label for="noiDung" class="form-label">Nội Dung</label> <span id="noiDungAsterisk">*</span>
                                <textarea class="form-control" id="noiDung" name="noiDung" rows="4"></textarea>
                            </div>
                            <div class="mb-3">
                                <label for="danhMuc" class="form-label">Danh Mục</label> <span id="danhMucAsterisk">*</span>
                                <input type="text" class="form-control" id="danhMuc" name="danhMuc">
                            </div>
                            <button type="submit" class="btn btn-primary">Thêm</button>
                        </form>
                        <a href="${pageContext.request.contextPath}/views/Home.jsp" class="btn btn-secondary mt-3">Quay về trang chính</a>
                    </div>
                </div>
            </div>
        </div>
    </div>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
