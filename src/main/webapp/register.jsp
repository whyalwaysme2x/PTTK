<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Đăng ký thành viên - ShopMan</title>
    <style>
        body { font-family: Arial, sans-serif; background:#f0f2f5; }
        .wrapper {
            width: 550px;
            margin: 40px auto;
            background:#fff;
            border:1px solid #ddd;
            box-shadow:0 0 6px rgba(0,0,0,0.15);
        }
        .title-bar {
            background:#17a2b8;
            color:#fff;
            padding:10px;
            font-weight:bold;
            text-align:center;
        }
        .content { padding:20px 30px; }
        table { width:100%; border-collapse:collapse; }
        td { padding:6px 4px; }
        label { display:inline-block; width:150px; }
        input[type="text"],input[type="password"],input[type="date"] {
            width:220px; padding:4px;
        }
        .btn {
            padding:6px 16px;
            background:#17a2b8;
            color:#fff;
            border:none;
            cursor:pointer;
        }
        .btn:hover { background:#117a8b; }
        .footer { margin-top:12px; text-align:center; }
        a { color:#007bff; text-decoration:none; }
    </style>
</head>
<body>
<div class="wrapper">
    <div class="title-bar">ĐĂNG KÝ THÀNH VIÊN</div>
    <div class="content">
        <form action="RegisterServlet" method="post">
            <table>
                <tr>
                    <td><label for="username">Tài khoản đăng nhập:</label></td>
                    <td><input type="text" id="username" name="username" required></td>
                </tr>
                <tr>
                    <td><label for="password">Mật khẩu:</label></td>
                    <td><input type="password" id="password" name="password" required></td>
                </tr>
                <tr>
                    <td><label for="fullName">Họ tên:</label></td>
                    <td><input type="text" id="fullName" name="fullName" required></td>
                </tr>
                <tr>
                    <td><label for="dob">Ngày sinh:</label></td>
                    <td><input type="date" id="dob" name="dob"></td>
                </tr>
                <tr>
                    <td><label for="address">Địa chỉ:</label></td>
                    <td><input type="text" id="address" name="address"></td>
                </tr>
                <tr>
                    <td><label for="phone">Số điện thoại:</label></td>
                    <td><input type="text" id="phone" name="phone"></td>
                </tr>
            </table>
            <div style="text-align:center; margin-top:15px;">
                <button type="submit" class="btn">Đăng ký</button>
            </div>
        </form>
        <div class="footer">
            Đã có tài khoản? <a href="login.jsp">Quay lại đăng nhập</a>
        </div>
    </div>
</div>
</body>
</html>
