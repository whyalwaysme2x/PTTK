package controller;

import dao.UserDAO;
import model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/profile")
public class ProfileServlet extends HttpServlet {

    private UserDAO userDAO;

    @Override
    public void init() throws ServletException {
        userDAO = new UserDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        // DỰ ÁN CỦA BẠN ĐANG DÙNG "loggedUser" LÀM TÊN SESSION
        User sessionUser = (session == null) ? null : (User) session.getAttribute("loggedUser");

        if (sessionUser == null) {
            // Không có user -> quay về trang login.jsp
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        // Đọc lại từ DB cho chắc (có thể bỏ qua nếu không cần)
        User freshUser = userDAO.getUserById(sessionUser.getId());
        if (freshUser == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        // Cập nhật lại user trong session
        session.setAttribute("loggedUser", freshUser);

        // Gửi user sang JSP (nếu muốn dùng requestScope.user)
        request.setAttribute("user", freshUser);

        // profile.jsp nằm ở root: src/main/webapp/profile.jsp
        request.getRequestDispatcher("/profile.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        HttpSession session = request.getSession(false);
        User user = (session == null) ? null : (User) session.getAttribute("loggedUser");

        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        // Lấy dữ liệu từ form
        String fullName = request.getParameter("fullName");
        String email    = request.getParameter("email");
        String phone    = request.getParameter("phone");
        String address  = request.getParameter("address");

        // Cập nhật vào object
        user.setFullName(fullName);
        user.setEmail(email);
        user.setPhone(phone);
        user.setAddress(address);

        boolean success = userDAO.updateProfile(user);

        if (success) {
            // update lại session cho đồng bộ
            session.setAttribute("loggedUser", user);
            request.setAttribute("message", "Cập nhật thông tin thành công!");
        } else {
            request.setAttribute("error", "Cập nhật thông tin thất bại, vui lòng thử lại!");
        }

        request.setAttribute("user", user);
        request.getRequestDispatcher("/profile.jsp").forward(request, response);
    }
}
