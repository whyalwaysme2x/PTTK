<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List" %>
<%@page import="model.Supplier" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Trang tìm nhà cung cấp - ShopMan</title>
        <style>
            body {
                font-family: Arial, sans-serif;
                display: flex;
                justify-content: center;
                align-items: center;
                height: 100vh;
                margin: 0;
                background-color: #f0f0f0;
            }
            .container {
                width: 60vw;
                height: 70vh;
                background-color: white;
                border: 1px solid #ccc;
                padding: 20px;
                border-radius: 5px;
                box-shadow: 0 0 10px rgba(0, 0, 0, 0.1);
            }
            .container h2 {
                text-align: center;
                margin-bottom: 20px;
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
            .search-container {
                display: flex;
                justify-content: space-between;
                margin-bottom: 15px;
            }

            .search-container form {
                display: flex;
                justify-content: space-between;
                min-width: 80%;
            }

            .search-container input[type="text"] {
                width: 80%;
                padding: 8px;
                border: 1px solid #ccc;
                border-radius: 5px;
            }
            .search-container button {
                padding: 8px 15px;
                background-color: #007bff;
                color: white;
                border: none;
                border-radius: 5px;
                cursor: pointer;
            }
            .search-container button:hover {
                background-color: #0056b3;
            }

            .table-container {
                height: 300px;
                overflow: auto;
            }

            table {
                width: 100%;
                border-collapse: collapse;
                margin-top: 10px;
            }
            table, th, td {
                border: 1px solid #ccc;
                padding: 8px;
                text-align: center;
            }
            th {
                background-color: #f8f8f8;
                position: sticky;
                top: 0;
            }
            .info-text {
                font-size: 0.9em;
                color: #555;
            }
            .msg {
                color: red;
                margin-top: 8px;
                text-align: center;
            }
        </style>
    </head>
    <body>
        <%
            @SuppressWarnings("unchecked")
            List<Supplier> dsNcc = (List<Supplier>) request.getAttribute("supplierList");
            String msg = (String) request.getAttribute("message");
        %>
        <div class="container">
            <div class="back-button">
                <button onclick="goBack()">Quay lại</button>
            </div>
            <h2>TÌM NHÀ CUNG CẤP</h2>

            <div class="search-container">
                <!-- Gửi search lên ImportGoodsServlet -->
                <form method="get" action="ImportGoodsServlet">
                    <input type="hidden" name="action" value="searchSupplier">
                    <input type="text" name="supplierName" placeholder="Nhập tên nhà cung cấp...">
                    <button type="submit">Tìm kiếm</button>
                </form>
                <!-- Đi tới màn thêm NCC -->
                <button onclick="goToAddSupplier()">Thêm mới</button>
            </div>

            <% if (msg != null) { %>
                <div class="msg"><%= msg %></div>
            <% } %>

            <div class="table-container">
                <table>
                    <thead>
                        <tr>
                            <th>STT</th>
                            <th>Tên nhà cung cấp</th>
                            <th>Địa chỉ</th>
                            <th>Số điện thoại</th>
                            <th>Chọn</th>
                        </tr>
                    </thead>
                    <tbody>
                        <% if (dsNcc != null && !dsNcc.isEmpty()) {
                               int index = 1;
                               for (Supplier ncc : dsNcc) { %>
                            <tr>
                                <td><%= index++ %></td>
                                <td><%= ncc.getName() %></td>
                                <td><%= ncc.getAddress() %></td>
                                <td><%= ncc.getPhone() %></td>
                                <td>
                                    <!-- Chọn NCC: post lên ImportGoodsServlet -->
                                    <form action="ImportGoodsServlet" method="post" style="margin:0;">
                                        <input type="hidden" name="action" value="chooseSupplier">
                                        <input type="hidden" name="supplierId" value="<%= ncc.getId() %>">
                                        <button type="submit">click để chọn</button>
                                    </form>
                                </td>
                            </tr>
                        <%   }
                           } else { %>
                            <tr>
                                <td colspan="5" style="text-align: center;">Không tìm thấy nhà cung cấp nào</td>
                            </tr>
                        <% } %>
                    </tbody>
                </table>
            </div>
        </div>
        <script>
            function goBack() {
                // Quay lại màn nhập hàng
                window.location.href = "importGoods.jsp";
            }

            function goToAddSupplier() {
                window.location.href = "addSupplier.jsp";
            }
        </script>
    </body>
</html>
