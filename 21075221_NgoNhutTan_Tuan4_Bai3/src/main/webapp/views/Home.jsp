<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Home</title>
<style>
	.container {
		width: 700px;
		border: 1px solid #000;
		margin: 0 auto;
	}
	.header {
		width: 100%;
		height: 100px;
	}
	img {
		width: 100%;
		height: 100px;		
	}
	nav {
		width: 100%;
		height: 30px;
		text-align: center;
		line-height: 30px;
		border-bottom: 1px solid #000;
	}
	.center {
		width: 100%;
		height: 400px;
	}
	footer {
		width: 100%;
		text-align: center;
		border-top: 1px solid #000;
		height: 30px;
		line-height: 30px;
	}
</style>
</head>
<body>
	<div class="container">
		<div class="header">
			<img alt="logo" src="${pageContext.request.contextPath}/resources/images/Logo.PNG">
		</div>
		<nav>
			<a href="${pageContext.request.contextPath}/listTinTuc">Danh sách tin tức</a> |
			<a href="${pageContext.request.contextPath}/tinTuc">Thêm tin tức mới</a> |
			<a href="${pageContext.request.contextPath}/quanLyTinTuc">Chức năng quản lý</a>
		</nav>
		<div class="center"></div>
		<footer>
			<p style="margin: 0">Nguyen Phi Vu-21040631-DHKTPM17TT</p>
		</footer>
	</div>
</body>
</html>