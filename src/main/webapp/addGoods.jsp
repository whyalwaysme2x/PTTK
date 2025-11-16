<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Thêm hàng hóa - ShopMan</title>
    <style>
        body { font-family: Arial, sans-serif; background:#f4f4f4;
               display:flex; justify-content:center; align-items:center; height:100vh; margin:0; }
        .container {
            width: 400px;
            padding: 20px;
            border: 1px solid #000;
            background-color: #fff;
            box-shadow: 0px 0px 10px rgba(0, 0, 0, 0.1);
        }
        .container h2 {
            font-weight: bold;
            text-align: center;
            margin-bottom: 20px;
        }
        .back-button { margin-bottom: 10px; text-align:left; }
        .back-button button {
            padding: 8px 15px;
            background-color: #6c757d;
            color: white;
            border: none;
            border-radius: 5px;
            cursor: pointer;
        }
        .back-button button:hover { background-color: #5a6268; }
        .form-group {
            display: flex;
            align-items: center;
            margin-bottom: 15px;
        }
        .form-group label {
            width: 120px;
            font-weight: bold;
        }
        .form-group input {
            width: calc(100% - 110px);
            padding: 8px;
            border: 1px solid #000;
            border-radius: 4px;
        }
        .buttons {
            margin-top: 20px;
            text-align: center;
        }
        .button {
            padding: 10px 20px;
            font-size: 16px;
            cursor: pointer;
            border: 1px solid #000;
            border-radius: 4px;
            background-color: #28a745;
            color: white;
        }
        .button:hover { background-color: #218838; }
        .error-message {
            color: red;
            font-weight: bold;
            text-align: center;
            margin-bottom: 15px;
        }
    </style>
</head>
<body>
<%
    String msg = (String) request.getAttribute("message");
%>
<div class="container">
    <div class="back-button">
        <button onclick="goBack()">Quay lại</button>
    </div>
    <h2>THÊM MỚI HÀNG HÓA</h2>
    <% if (msg != null) { %>
        <div class="error-message"><%= msg %></div>
    <% } %>
    <form action="ImportGoodsServlet" method="post">
        <input type="hidden" name="action" value="addGoods">
        <div class="form-group">
            <label for="name">Tên hàng:</label>
            <input type="text" id="name" name="name" required>
        </div>
        <div class="form-group">
            <label for="unit">Đơn vị:</label>
            <input type="text" id="unit" name="unit" required>
        </div>
        <div class="form-group">
            <label for="description">Mô tả:</label>
            <input type="text" id="description" name="description">
        </div>
        <div class="buttons">
            <button type="submit" class="button">Thêm</button>
        </div>
    </form>
</div>

<script>
    function goBack() {
        window.location.href = "selectGoods.jsp";
    }
</script>
</body>
</html>
