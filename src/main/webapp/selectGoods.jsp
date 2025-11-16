<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List, model.Goods" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Chọn hàng hóa - ShopMan</title>
    <style>
        body { font-family: Arial, sans-serif; background:#f0f2f5; }
        .container {
            width: 900px;
            margin: 30px auto;
            background:#fff;
            border:1px solid #ddd;
            box-shadow:0 0 6px rgba(0,0,0,0.1);
        }
        .header {
            background:#28a745;
            padding:10px 20px;
            font-weight:bold;
            color:#fff;
        }
        .content { padding:20px; }
        .btn {
            padding:5px 12px;
            background:#007bff;
            color:#fff;
            border:none;
            cursor:pointer;
            text-decoration:none;
            display:inline-block;
        }
        .btn.secondary { background:#6c757d; }
        table {
            width:100%;
            border-collapse:collapse;
            margin-top:15px;
        }
        th, td { border:1px solid #ccc; padding:6px; }
        th { background:#f0f0f0; }
        .message { color:red; margin-top:5px; }
    </style>
</head>
<body>
<%
    @SuppressWarnings("unchecked")
    List<Goods> goodsList = (List<Goods>) request.getAttribute("goodsList");
    String msg = (String) request.getAttribute("message");
%>
<div class="container">
    <div class="header">CHỌN HÀNG HÓA NHẬP</div>
    <div class="content">
        <form action="ImportGoodsServlet" method="get" style="margin-bottom:10px;">
            <input type="hidden" name="action" value="searchGoods">
            Tên hàng hóa:
            <input type="text" name="goodsName" style="width:250px;">
            <button type="submit" class="btn">Tìm kiếm</button>
            <a href="importGoods.jsp" class="btn secondary">Quay lại</a>
        </form>

        <a href="addGoods.jsp" class="btn">Thêm hàng hóa mới</a>

        <% if (msg != null) { %>
        <div class="message"><%= msg %></div>
        <% } %>

        <% if (goodsList != null && !goodsList.isEmpty()) { %>
        <table>
            <tr>
                <th>Mã</th>
                <th>Tên hàng</th>
                <th>Đơn vị</th>
                <th>Mô tả</th>
                <th>Thêm vào phiếu nhập</th>
            </tr>
            <% for (Goods g : goodsList) { %>
            <tr>
                <td><%= g.getId() %></td>
                <td><%= g.getName() %></td>
                <td><%= g.getUnit() %></td>
                <td><%= g.getDescription() %></td>
                <td>
                    <form action="ImportGoodsServlet" method="post" style="margin:0;">
                        <input type="hidden" name="action" value="addItemToCart">
                        <input type="hidden" name="goodsId" value="<%= g.getId() %>">
                        SL:
                        <input type="number" name="quantity" value="1" min="1" style="width:60px;">
                        Đơn giá:
                        <input type="number" step="0.01" name="unitPrice" value="0" style="width:80px;">
                        <button type="submit" class="btn">Thêm</button>
                    </form>
                </td>
            </tr>
            <% } %>
        </table>
        <% } else { %>
        <p><em>Không có hàng hóa nào.</em></p>
        <% } %>
    </div>
</div>
</body>
</html>
