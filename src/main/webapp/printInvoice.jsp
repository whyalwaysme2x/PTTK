<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="model.ImportInvoice, java.util.List, model.ImportGoods, model.Supplier, model.Staff" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Hóa đơn nhập hàng - ShopMan</title>
    <style>
        body { font-family: Arial, sans-serif; background:#f0f2f5; }
        .container {
            width: 900px;
            margin: 30px auto;
            background:#fff;
            border:1px solid #ddd;
            box-shadow:0 0 6px rgba(0,0,0,0.1);
            padding:20px 25px;
        }
        h2, h3 { margin:5px 0; }
        table {
            width:100%;
            border-collapse:collapse;
            margin-top:10px;
        }
        th, td {
            border:1px solid #ccc;
            padding:6px;
        }
        th { background:#f0f0f0; }
        .btn {
            padding:5px 12px;
            background:#007bff;
            color:#fff;
            border:none;
            cursor:pointer;
            text-decoration:none;
            display:inline-block;
        }
        .footer { margin-top:15px; text-align:right; }
    </style>
</head>
<body>
<%
    ImportInvoice invoice = (ImportInvoice) request.getAttribute("savedInvoice");
    @SuppressWarnings("unchecked")
    List<ImportGoods> items = (List<ImportGoods>) request.getAttribute("savedItems");
%>
<div class="container">
    <h2>HÓA ĐƠN NHẬP HÀNG</h2>
    <hr>
    <%
        if (invoice == null || items == null) {
    %>
        <p><em>Không tìm thấy dữ liệu hóa đơn. Vui lòng quay lại màn nhập hàng.</em></p>
        <a href="importGoods.jsp" class="btn">Quay lại</a>
    <%
        } else {
            Supplier s = invoice.getSupplier();
            Staff staff = invoice.getStaff();
    %>
    <h3>Thông tin hóa đơn</h3>
    <table>
        <tr>
            <th>Mã hóa đơn</th>
            <td><%= invoice.getId() %></td>
            <th>Nhân viên nhập</th>
            <td><%= staff!=null ? staff.getFullName() : "" %></td>
        </tr>
        <tr>
            <th>Nhà cung cấp</th>
            <td colspan="3">
                <% if (s != null) { %>
                    <strong><%= s.getName() %></strong>,
                    Địa chỉ: <%= s.getAddress() %>,
                    SĐT: <%= s.getPhone() %>
                <% } %>
            </td>
        </tr>
    </table>

    <h3>Danh sách hàng hóa</h3>
    <table>
        <tr>
            <th>STT</th>
            <th>Tên hàng</th>
            <th>Đơn vị</th>
            <th>Đơn giá nhập</th>
            <th>Số lượng</th>
            <th>Thành tiền</th>
        </tr>
        <%
            int i = 1;
            double total = 0;
            for (ImportGoods it : items) {
                double line = it.getSubTotal().doubleValue();
                total += line;
        %>
        <tr>
            <td><%= i++ %></td>
            <td><%= it.getGoods().getName() %></td>
            <td><%= it.getGoods().getUnit() %></td>
            <td><%= it.getUnitPrice() %></td>
            <td><%= it.getQuantity() %></td>
            <td><%= line %></td>
        </tr>
        <%
            }
        %>
        <tr>
            <th colspan="5" style="text-align:right;">Tổng tiền:</th>
            <th><%= total %></th>
        </tr>
    </table>

    <div class="footer">
        <button class="btn" onclick="window.print();">In hóa đơn</button>
        <a href="home_management.jsp" class="btn">Về trang chủ</a>
    </div>
    <%
        }
    %>
</div>
</body>
</html>
