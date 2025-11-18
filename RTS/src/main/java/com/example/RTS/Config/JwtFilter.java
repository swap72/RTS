package com.example.RTS.Config;

import com.example.RTS.Utilities.JwtUtil;
import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Component;
import java.io.IOException;

@Component
public class JwtFilter implements Filter {

    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest request = (HttpServletRequest) req;
        String authHeader = request.getHeader("Authorization");

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            throw new ServletException("Missing or invalid Authorization header");
        }

        String token = authHeader.substring(7);

        try {
            JwtUtil.validate(token);  // Validate token
        } catch (Exception e) {
            throw new ServletException("Invalid JWT token: " + e.getMessage());
        }

        chain.doFilter(req, res);
    }
}
