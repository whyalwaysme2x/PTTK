package controller;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.UserDAO;
import model.Customer;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private UserDAO userDAO;

    public RegisterServlet() {
        super();
        userDAO = new UserDAO();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String fullName = request.getParameter("fullName");
        String dobStr   = request.getParameter("dob");
        String address  = request.getParameter("address");
        String phone    = request.getParameter("phone");

        Date dob = null;
        try {
            if (dobStr != null && !dobStr.isEmpty()) {
                dob = new SimpleDateFormat("yyyy-MM-dd").parse(dobStr);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        Customer c = new Customer();
        c.setUsername(username);
        c.setPassword(password);
        c.setFullName(fullName);
        c.setBirthDate(dob);
        c.setAddress(address);
        c.setPhone(phone);
        c.setRole("CUSTOMER");

        boolean ok = userDAO.addCustomer(c);
        if (ok) {
            request.setAttribute("message", "Đăng ký thành công, mời đăng nhập!");
        } else {
            request.setAttribute("message", "Đăng ký thất bại, tài khoản có thể đã tồn tại!");
        }
        request.getRequestDispatcher("login.jsp").forward(request, response);
    }
}
