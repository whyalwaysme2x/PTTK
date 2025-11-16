<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="model.User" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Trang chủ nhân viên kho</title>
        <style>
            body {
                display: flex;
                justify-content: center;
                align-items: center;
                height: 100vh;
                margin: 0;
                background-color: #f0f2f5;
                font-family: Arial, sans-serif;
            }
            .container {
                text-align: center;
                padding: 20px;
                background-color: #fff;
                box-shadow: 0px 4px 8px rgba(0, 0, 0, 0.2);
                border-radius: 8px;
            }
            .label-home {
                font-size: 24px;
                font-weight: bold;
                margin-bottom: 20px;
                color: #333;
            }
            .btn-main, .btn-logout {
                padding: 10px 20px;
                font-size: 16px;
                width: 220px;
                background-color: #4CAF50;
                color: #fff;
                border: none;
                border-radius: 4px;
                cursor: pointer;
                transition: background-color 0.3s ease;
                margin-bottom: 10px;
            }
            .btn-logout {
                background-color: #b0b0b0;
            }
            .btn-main:hover {
                background-color: #45a049;
            }
            .btn-logout:hover {
                background-color: #9e9e9e;
            }
        </style>
    </head>
    <body>
        <%
            User u = (User)session.getAttribute("loggedUser");
            if (u == null) {
                response.sendRedirect("login.jsp");
                return;
            }
            String action = request.getParameter("action");
            if(action == null || action.trim().length() ==0) {
                session.removeAttribute("selectedSupplier");
                session.removeAttribute("importCart");
            }
        %>
        <div class="container">
            <div class="label-home">
                Trang chủ nhân viên quản lý, chào mừng
                <%= (u.getFullName()!=null && !u.getFullName().isEmpty()) ? u.getFullName() : u.getUsername() %>
            </div>

            <!-- Nút My Profile -->
            <form action="<%=request.getContextPath()%>/profile" method="get">
                <input type="submit" class="btn-main" value="Thông tin cá nhân (My Profile)">
            </form>

            <form action="importGoods.jsp" method="get">
                <input type="submit" class="btn-main" value="Nhập hàng từ NCC">
            </form>
            <form action="<%=request.getContextPath()%>/LogoutServlet" method="get">
                <input type="submit" class="btn-logout" value="Đăng xuất">
            </form>
        </div>
    </body>
</html>
