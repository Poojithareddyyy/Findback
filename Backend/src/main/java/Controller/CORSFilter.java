package Controller;

import java.io.IOException;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class CORSFilter implements Filter {

    @Override
    public void init(FilterConfig config)
            throws ServletException {
    }

    @Override
    public void doFilter(ServletRequest request,
                         ServletResponse response,
                         FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req =
                (HttpServletRequest) request;

        HttpServletResponse res =
                (HttpServletResponse) response;

        String origin = req.getHeader("Origin");

        String frontendOrigin =
                System.getenv("FRONTEND_ORIGIN");

        res.addHeader("Vary", "Origin");

        boolean allowed =
                origin != null &&
                (
                    origin.equals("http://127.0.0.1:5500") ||
                    origin.equals("http://localhost:5500") ||
                    origin.equals("http://127.0.0.1:5501") ||
                    origin.equals("http://localhost:5501") ||
                    origin.equals(frontendOrigin)
                );

        if (allowed) {

            res.setHeader(
                "Access-Control-Allow-Origin", origin);

            res.setHeader(
                "Access-Control-Allow-Methods",
                "GET, POST, PUT, DELETE, OPTIONS");

            res.setHeader(
                "Access-Control-Allow-Headers",
                "Authorization, Content-Type");

            res.setHeader(
                "Access-Control-Max-Age", "3600");
        }

        if ("OPTIONS".equalsIgnoreCase(req.getMethod())
                && allowed) {

            res.setStatus(HttpServletResponse.SC_OK);
            return;
        }

        chain.doFilter(request, response);
    }

    @Override
    public void destroy() {
    }
}