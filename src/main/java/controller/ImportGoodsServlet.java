package controller;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import dao.GoodsDAO;
import dao.ImportGoodsDAO;
import dao.ImportInvoiceDAO;
import dao.SupplierDAO;
import model.Goods;
import model.ImportGoods;
import model.ImportInvoice;
import model.Staff;
import model.Supplier;
import model.User;

@WebServlet("/ImportGoodsServlet")
public class ImportGoodsServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private SupplierDAO supplierDAO;
    private GoodsDAO goodsDAO;
    private ImportInvoiceDAO importInvoiceDAO;
    private ImportGoodsDAO importGoodsDAO;

    public ImportGoodsServlet() {
        super();
        supplierDAO = new SupplierDAO();
        goodsDAO = new GoodsDAO();
        importInvoiceDAO = new ImportInvoiceDAO();
        importGoodsDAO = new ImportGoodsDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        String action = request.getParameter("action");

        if (action == null || action.isEmpty()) {
            response.sendRedirect("importGoods.jsp");
            return;
        }

        switch (action) {
            case "searchSupplier": {
                String name = request.getParameter("supplierName");
                if (name == null) name = "";
                List<Supplier> list = supplierDAO.searchSupplierByName(name);
                request.setAttribute("supplierList", list);
                request.getRequestDispatcher("selectSupplier.jsp").forward(request, response);
                break;
            }
            case "searchGoods": {
                String name = request.getParameter("goodsName");
                if (name == null) name = "";
                List<Goods> list = goodsDAO.searchGoodsByName(name);
                request.setAttribute("goodsList", list);
                request.getRequestDispatcher("selectGoods.jsp").forward(request, response);
                break;
            }
            default:
                response.sendRedirect("importGoods.jsp");
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        String action = request.getParameter("action");
        HttpSession session = request.getSession();

        if (action == null) {
            response.sendRedirect("importGoods.jsp");
            return;
        }

        switch (action) {

            case "chooseSupplier": {
                int supplierId = Integer.parseInt(request.getParameter("supplierId"));
                Supplier s = supplierDAO.findById(supplierId);
                session.setAttribute("selectedSupplier", s);
                response.sendRedirect("importGoods.jsp");
                break;
            }

            case "addSupplier": {
                String name = request.getParameter("name");
                String address = request.getParameter("address");
                String phone = request.getParameter("phone");

                Supplier s = new Supplier();
                s.setName(name);
                s.setAddress(address);
                s.setPhone(phone);

                boolean ok = supplierDAO.addSupplier(s);
                if (ok) {
                    response.sendRedirect("ImportGoodsServlet?action=searchSupplier");
                } else {
                    request.setAttribute("message", "Lưu nhà cung cấp không thành công!");
                    request.getRequestDispatcher("addSupplier.jsp").forward(request, response);
                }
                break;
            }

            case "addGoods": {
                String name = request.getParameter("name");
                String unit = request.getParameter("unit");
                String desc = request.getParameter("description");

                Goods g = new Goods(name, unit, desc);
                boolean ok = goodsDAO.addGoods(g);
                if (ok) {
                    response.sendRedirect("ImportGoodsServlet?action=searchGoods");
                } else {
                    request.setAttribute("message", "Lưu hàng hóa không thành công!");
                    request.getRequestDispatcher("addGoods.jsp").forward(request, response);
                }
                break;
            }

            case "addItemToCart": {
                int goodsId = Integer.parseInt(request.getParameter("goodsId"));
                int quantity = Integer.parseInt(request.getParameter("quantity"));
                String unitPriceStr = request.getParameter("unitPrice");
                BigDecimal unitPrice = new BigDecimal(unitPriceStr);

                Goods g = goodsDAO.findById(goodsId);
                if (g == null) {
                    response.sendRedirect("ImportGoodsServlet?action=searchGoods");
                    return;
                }

                List<ImportGoods> cart =
                        (List<ImportGoods>) session.getAttribute("importCart");
                if (cart == null) {
                    cart = new ArrayList<>();
                }

                ImportGoods item = new ImportGoods();
                item.setGoods(g);
                item.setQuantity(quantity);
                item.setUnitPrice(unitPrice);
                cart.add(item);

                session.setAttribute("importCart", cart);
                response.sendRedirect("importGoods.jsp");
                break;
            }

            case "confirmImport": {
                Supplier supplier = (Supplier) session.getAttribute("selectedSupplier");
                List<ImportGoods> cart =
                        (List<ImportGoods>) session.getAttribute("importCart");
                User u = (User) session.getAttribute("loggedUser");

                if (supplier == null || cart == null || cart.isEmpty() || u == null) {
                    request.setAttribute("message", "Vui lòng chọn nhà cung cấp và hàng hóa trước!");
                    request.getRequestDispatcher("importGoods.jsp").forward(request, response);
                    return;
                }

                BigDecimal total = BigDecimal.ZERO;
                for (ImportGoods item : cart) {
                    total = total.add(item.getSubTotal());
                }

                ImportInvoice invoice = new ImportInvoice();
                invoice.setSupplier(supplier);
                Staff staff = new Staff();
                staff.setId(u.getId());
                staff.setUsername(u.getUsername());
                staff.setFullName(u.getFullName());
                staff.setRole(u.getRole());
                invoice.setStaff(staff);
                invoice.setTotalAmount(total);

                int newId = importInvoiceDAO.saveImportInvoice(invoice, u.getId(), supplier.getId());
                if (newId <= 0) {
                    request.setAttribute("message", "Lưu hóa đơn nhập không thành công!");
                    request.getRequestDispatcher("importGoods.jsp").forward(request, response);
                    return;
                }

                boolean ok = importGoodsDAO.saveImportGoods(cart, newId);
                if (!ok) {
                    request.setAttribute("message", "Lưu chi tiết hàng nhập không thành công!");
                    request.getRequestDispatcher("importGoods.jsp").forward(request, response);
                    return;
                }

                invoice.setItems(cart);
                request.setAttribute("savedInvoice", invoice);
                request.setAttribute("savedItems", cart);

                session.removeAttribute("selectedSupplier");
                session.removeAttribute("importCart");

                request.getRequestDispatcher("printInvoice.jsp").forward(request, response);
                break;
            }

            default:
                response.sendRedirect("importGoods.jsp");
        }
    }
}
