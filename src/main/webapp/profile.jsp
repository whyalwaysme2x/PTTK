<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" language="java" %>
<%@ page import="model.User" %>

<%
    // Kiểm tra đăng nhập
    User u = (User) session.getAttribute("loggedUser");
    if (u == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    String message = (String) request.getAttribute("message");
    String error = (String) request.getAttribute("error");
%>

<!DOCTYPE html>
<html>
<head>
    <title>My Profile</title>
    <meta charset="UTF-8">
    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"/>
</head>
<body>
<div class="container mt-4">
    <h2>Thông tin cá nhân</h2>

    <% if (message != null) { %>
        <div class="alert alert-success"><%= message %></div>
    <% } %>

    <% if (error != null) { %>
        <div class="alert alert-danger"><%= error %></div>
    <% } %>

    <form action="profile" method="post" class="mt-3">

        <div class="mb-3">
            <label class="form-label">Username</label>
            <input type="text" class="form-control"
                   value="<%= u.getUsername() %>" disabled />
        </div>

        <div class="mb-3">
            <label class="form-label">Họ tên</label>
            <input type="text" name="fullName" class="form-control"
                   value="<%= u.getFullName() %>" required />
        </div>

        <div class="mb-3">
            <label class="form-label">Email</label>
            <input type="email" name="email" class="form-control"
                   value="<%= (u.getEmail() != null ? u.getEmail() : "") %>" />
        </div>

        <div class="mb-3">
            <label class="form-label">Số điện thoại</label>
            <input type="text" name="phone" class="form-control"
                   value="<%= (u.getPhone() != null ? u.getPhone() : "") %>" />
        </div>

        <div class="mb-3">
            <label class="form-label">Địa chỉ</label>
            <input type="text" name="address" class="form-control"
                   value="<%= (u.getAddress() != null ? u.getAddress() : "") %>" />
        </div>

        <button type="submit" class="btn btn-primary">Lưu thay đổi</button>

        <!-- Quay lại trang trước đó -->
        <button type="button" class="btn btn-secondary" onclick="history.back()">Quay lại</button>
    </form>
</div>
</body>
</html>
