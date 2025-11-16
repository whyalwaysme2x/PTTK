<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="model.Supplier, java.util.List, model.ImportGoods, model.User" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Nhập hàng - ShopMan</title>
    <style>
        body { font-family: Arial, sans-serif; background:#f0f0f0; }
        .container {
            width: 80vw;
            height: 80vh;
            background-color: white;
            border: 1px solid #ccc;
            padding: 20px;
            border-radius: 5px;
            box-shadow: 0 0 10px rgba(0, 0, 0, 0.1);
            margin: 40px auto;
        }
        .container h2 {
            text-align: center;
            margin-bottom: 20px;
        }
        .main-content {
            display: flex;
            align-items: flex-start;
        }
        .button-container {
            display: flex;
            flex-direction: column;
            margin-right: 20px;
            padding: 10px;
            border: 1px solid #ccc;
            border-radius: 5px;
        }
        .button-container button {
            padding: 10px;
            margin-bottom: 10px;
            width: 150px;
            background-color: #007bff;
            color: white;
            border: none;
            border-radius: 5px;
            cursor: pointer;
        }
        .button-container button:hover {
            background-color: #0056b3;
        }
        .info-table-container {
            flex: 1;
            padding: 10px;
            border: 1px solid #ccc;
            border-radius: 5px;
        }
        .info { margin-bottom: 10px; }
        table {
            width: 100%;
            border-collapse: collapse;
        }
        table, th, td {
            border: 1px solid #ccc;
            padding: 8px;
            text-align: center;
        }
        th { background-color: #f8f8f8; }
        .table-footer {
            text-align: right;
            padding: 8px;
            font-weight: bold;
        }
        .confirm-button {
            display: flex;
            justify-content: center;
            margin-top: 20px;
        }
        .confirm-button button {
            padding: 10px 20px;
            background-color: #28a745;
            color: white;
            border: none;
            border-radius: 5px;
            cursor: pointer;
        }
        .confirm-button button:hover {
            background-color: #218838;
        }
        .back-button {
            margin-bottom: 10px;
        }
        .back-button button {
            padding: 8px 15px;
            background-color: #6c757d;
            color: white;
            border: none;
            border-radius: 5px;
            cursor: pointer;
        }
        .back-button button:hover {
            background-color: #5a6268;
        }
        .msg { color:red; text-align:center; margin-bottom:8px; }
    </style>
</head>
<body>
<%
    User u = (User) session.getAttribute("loggedUser");
    if (u == null || !"MANAGER".equalsIgnoreCase(u.getRole())) {
        response.sendRedirect("login.jsp");
        return;
    }

    Supplier supplier = (Supplier) session.getAttribute("selectedSupplier");
    @SuppressWarnings("unchecked")
    List<ImportGoods> cart = (List<ImportGoods>) session.getAttribute("importCart");

    double tongTien = 0;
    if (cart != null) {
        for (ImportGoods item : cart) {
            tongTien += item.getSubTotal().doubleValue();
        }
    }

    String msg = (String) request.getAttribute("message");
%>
<div class="container">
    <div class="back-button">
        <button onclick="goBack()">Quay lại trang chủ</button>
    </div>
    <h2>NHẬP HÀNG</h2>

    <% if (msg != null) { %>
        <div class="msg"><%= msg %></div>
    <% } %>

    <div class="main-content">
        <div class="button-container">
            <form action="ImportGoodsServlet" method="get">
                <input type="hidden" name="action" value="searchSupplier">
                <button>Chọn nhà cung cấp</button>
            </form>
            <form action="ImportGoodsServlet" method="get">
                <input type="hidden" name="action" value="searchGoods">
                <button>Chọn hàng hóa</button>
            </form>
        </div>

        <div class="info-table-container">
            <div class="info">
                <p>Nhân viên nhập kho: <%= u.getFullName() != null ? u.getFullName() : u.getUsername() %></p>
                <p>Bên cung cấp: <%= supplier!=null ? supplier.getName() : "" %></p>
                <p>Địa chỉ: <%= supplier!=null ? supplier.getAddress() : "" %></p>
                <p>Số điện thoại: <%= supplier!=null ? supplier.getPhone() : "" %></p>
            </div>

            <table>
                <thead>
                <tr>
                    <th>STT</th>
                    <th>Tên hàng</th>
                    <th>Đơn vị</th>
                    <th>Đơn giá</th>
                    <th>Số lượng</th>
                    <th>Thành tiền</th>
                </tr>
                </thead>
                <tbody>
                <%
                    if (cart != null && !cart.isEmpty()) {
                        int i = 1;
                        for (ImportGoods item : cart) {
                %>
                <tr>
                    <td><%= i++ %></td>
                    <td><%= item.getGoods().getName() %></td>
                    <td><%= item.getGoods().getUnit() %></td>
                    <td><%= item.getUnitPrice() %></td>
                    <td><%= item.getQuantity() %></td>
                    <td><%= item.getSubTotal() %></td>
                </tr>
                <%
                        }
                    }
                %>
                </tbody>
                <tfoot>
                <tr>
                    <td colspan="5" class="table-footer">Tổng:</td>
                    <td><%= tongTien %></td>
                </tr>
                </tfoot>
            </table>
        </div>
    </div>
    <div class="confirm-button">
        <form action="ImportGoodsServlet" method="post">
            <input type="hidden" name="action" value="confirmImport">
            <button type="submit">Xác nhận & In hóa đơn</button>
        </form>
    </div>
</div>
<script>
    function goBack() {
        window.location.href = "home_management.jsp";
    }
</script>
</body>
</html>
