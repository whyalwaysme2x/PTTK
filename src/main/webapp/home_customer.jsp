<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="model.User" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Trang chủ khách hàng - ShopMan</title>
    <style>
        body { font-family: Arial, sans-serif; background:#f0f2f5; }
        .container {
            width: 700px;
            margin: 50px auto;
            background:#fff;
            border:1px solid #ddd;
            box-shadow:0 0 6px rgba(0,0,0,0.1);
        }
        .header {
            background:#28a745;
            color:#fff;
            padding:10px 20px;
            font-weight:bold;
        }
        .topbar {
            padding:8px 20px;
            background:#f7f7f7;
            border-bottom:1px solid #ddd;
            text-align:right;
        }
        .topbar a { color:#007bff; text-decoration:none; }
        .content { padding:20px; }
    </style>
</head>
<body>
<%
    User u = (User) session.getAttribute("loggedUser");
    if (u == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>
<div class="container">
    <div class="header">
        HỆ THỐNG QUẢN LÝ BÁN HÀNG BÁCH HÓA - KHÁCH HÀNG
    </div>
    <div class="topbar">
        Xin chào, <strong><%= u.getUsername() %></strong>
        |
        <a href="<%=request.getContextPath()%>/profile">My Profile</a>
        |
        <a href="<%=request.getContextPath()%>/LogoutServlet">Đăng xuất</a>
    </div>
    <div class="content">
        <p>Trang này bạn có thể bổ sung các chức năng tìm kiếm, đặt hàng... Sau.</p>
    </div>
</div>
</body>
</html>
