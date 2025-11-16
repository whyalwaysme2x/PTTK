<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Đăng nhập - ShopMan</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f0f2f5;
        }
        .wrapper {
            width: 400px;
            margin: 80px auto;
            background: #fff;
            border: 1px solid #ddd;
            border-radius: 4px;
            box-shadow: 0 0 6px rgba(0,0,0,0.15);
        }
        .title-bar {
            background: #007bff;
            color: #fff;
            padding: 12px;
            font-weight: bold;
            text-align: center;
        }
        .content {
            padding: 20px 30px 25px 30px;
        }
        .row {
            margin-bottom: 12px;
        }
        label {
            display: inline-block;
            width: 110px;
        }
        input[type="text"],
        input[type="password"] {
            width: 220px;
            padding: 4px;
        }
        .btn {
            padding: 6px 16px;
            background: #007bff;
            color: #fff;
            border: none;
            cursor: pointer;
        }
        .btn:hover {
            background: #0056b3;
        }
        .message {
            color: red;
            margin-bottom: 10px;
            text-align: center;
        }
        .footer {
            text-align: center;
            margin-top: 10px;
        }
        a {
            color: #007bff;
            text-decoration: none;
        }
    </style>
</head>
<body>
<div class="wrapper">
    <div class="title-bar">
        HỆ THỐNG QUẢN LÝ BÁN HÀNG BÁCH HÓA - ĐĂNG NHẬP
    </div>
    <div class="content">
        <%
            String msg = (String) request.getAttribute("message");
            if (msg != null) {
        %>
        <div class="message"><%= msg %></div>
        <%
            }
        %>

        <form action="LoginServlet" method="post">
            <div class="row">
                <label for="username">Tài khoản:</label>
                <input type="text" name="username" id="username" required>
            </div>
            <div class="row">
                <label for="password">Mật khẩu:</label>
                <input type="password" name="password" id="password" required>
            </div>
            <div class="row" style="text-align:center; margin-top:18px;">
                <button type="submit" class="btn">Đăng nhập</button>
            </div>
        </form>

        <div class="footer">
            Chưa có tài khoản?
            <a href="register.jsp">Đăng ký thành viên</a>
        </div>
    </div>
</div>
</body>
</html>
