<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Quản Lý Tin Tức</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/css/bootstrap.min.css" rel="stylesheet">
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/js/bootstrap.bundle.min.js"></script>
    <script>
        function confirmDelete() {
            return confirm("Bạn có chắc chắn muốn xóa tin tức này không?");
        }
    </script>
</head>
<body class="bg-light">
    <div class="container mt-5">
        <h2 class="text-center">Danh Sách Tin Tức</h2>
        <table class="table table-bordered">
            <thead>
                <tr>
                    <th>Mã Tin Tức</th>
                    <th>Tiêu Đề</th>
                    <th>Nội Dung</th>
                    <th>Liên Kết</th>
                    <th>Danh Mục</th>
                    <th>Thao Tác</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="tinTuc" items="${tinTucList}">
                    <tr>
                        <td>${tinTuc.maTT}</td>
                        <td>${tinTuc.tieuDe}</td>
                        <td>${tinTuc.noidungTT}</td>
                        <td>${tinTuc.lienKet}</td>
                        <td>${tinTuc.danhMuc.tenDM}</td>
                        <td>
                            <form action="quanLyTinTuc" method="post" style="display:inline;" onsubmit="return confirmDelete();">
                                <input type="hidden" name="maTT" value="${tinTuc.maTT}" />
                                <button type="submit" class="btn btn-danger">Hủy</button>
                            </form>
                        </td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
        <a href="${pageContext.request.contextPath}/views/Home.jsp" class="btn btn-primary mt-3">Quay về trang chính</a>
    </div>
</body>
</html>
