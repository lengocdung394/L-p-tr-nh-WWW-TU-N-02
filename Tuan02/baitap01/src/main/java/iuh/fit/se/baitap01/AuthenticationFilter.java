package iuh.fit.se.baitap01;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
@WebFilter("/secure/*")
public class AuthenticationFilter implements Filter {
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {

    }

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) servletRequest;
        HttpServletResponse res = (HttpServletResponse) servletResponse;
        // Lay session
        HttpSession session = req.getSession(false);// false neu chua co thi tra ve null
        // Nếu create = true → nếu chưa có session thì tạo mới session rồi trả về.
        // Nếu create = false → nếu chưa có session thì trả về null, không tạo mới
        if (session == null || session.getAttribute("user") == null) {
            // neu chua login thi chuyen huong
            res.sendRedirect(req.getContextPath() + "/login.html");
        } else {
            filterChain.doFilter(servletRequest, servletResponse);
        }

    }

    @Override
    public void destroy() {

    }
}
