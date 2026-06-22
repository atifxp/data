package com.example.interceptor.filter;

import jakarta.servlet.*;

import java.io.IOException;

public class AuthorizationFilter implements Filter {
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        System.out.println("Inside Authorization Filter");
        chain.doFilter(request,response);
        System.out.println("Authorization Filter Complete");
    }
}
