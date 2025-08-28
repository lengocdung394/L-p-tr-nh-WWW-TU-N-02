package iuh.fit.se.baitap01;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;

import java.io.IOException;
@WebFilter("/*")

public class LoggingFilter implements Filter {
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        Filter.super.init(filterConfig);
    }

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest)  servletRequest;
        // truoc khi request di vao servlet
        System.out.println("Request URL : " + req.getRequestURL().toString());
        // cho di tiep xuong Servlet
        filterChain.doFilter(servletRequest, servletResponse);
        // sau khi servlet tra respone
        System.out.println("Respone da gui xong cho client");
    }

    @Override
    public void destroy() {

    }
}
