	<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
	<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
	<!DOCTYPE html>
	<html lang="en">
	<head>
	    <meta charset="UTF-8">
	    <title>Danh Sách Tin Tức Theo Danh Mục</title>
	    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/css/bootstrap.min.css" rel="stylesheet">
	    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/js/bootstrap.bundle.min.js"></script>
	</head>
	<body class="bg-light">
	    <div class="container mt-5">
	        <h2 class="text-center mb-4">Danh Sách Tin Tức Theo Danh Mục</h2>
			<a href="${pageContext.request.contextPath}/views/Home.jsp" class="btn btn-primary mb-4">Quay về trang chính</a>
	        <div class="mb-4">
	            <h4>Chọn Danh Mục:</h4>
	            <div class="list-group">
	                <a href="${pageContext.request.contextPath}/listTinTuc" class="list-group-item list-group-item-action">Tất cả Danh Mục</a>
	                <c:forEach var="danhMuc" items="${danhMucList}">
	    				<a href="listTinTuc?maDM=${danhMuc.maDM}" class="list-group-item list-group-item-action">${danhMuc.tenDM}</a>
					</c:forEach>
	            </div>
	        </div>
	
	        <c:if test="${empty tinTucMap}">
	            <p class="text-center text-danger">Không có tin tức nào được tìm thấy.</p>
	        </c:if>
	
	        <c:forEach var="entry" items="${tinTucMap}">
	            <h3>${entry.key.tenDM}</h3>
	            <table class="table table-bordered mb-5">
	                <thead>
	                    <tr>
	                        <th>Mã Tin Tức</th>
	                        <th>Tiêu Đề</th>
	                        <th>Nội Dung</th>
	                        <th>Liên Kết</th>
	                    </tr>
	                </thead>
	                <tbody>
	                    <c:if test="${empty entry.value}">
	                        <tr>
	                            <td colspan="4" class="text-center">Không có tin tức nào trong danh mục này.</td>
	                        </tr>
	                    </c:if>
	                    <c:forEach var="tinTuc" items="${entry.value}">
	                        <tr>
	                            <td>${tinTuc.maTT}</td>
	                            <td>${tinTuc.tieuDe}</td>
	                            <td>${tinTuc.noidungTT}</td>
	                            <td><a href="${tinTuc.lienKet}" target="_blank">Xem chi tiết</a></td>
	                        </tr>
	                    </c:forEach>
	                </tbody>
	            </table>
	        </c:forEach>
	    </div>
	</body>
	</html>