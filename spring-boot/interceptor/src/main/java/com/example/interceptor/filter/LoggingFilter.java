package com.example.interceptor.filter;
import jakarta.servlet.*;

import java.io.IOException;

public class LoggingFilter implements Filter {
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws ServletException, IOException {
        System.out.println("Inside Logging Filter");
        chain.doFilter(request,response);
        System.out.println("Logging Filter Complete");
    }
}
