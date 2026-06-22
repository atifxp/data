package com.example.interceptor.configuration;

import com.example.interceptor.filter.AuthorizationFilter;
import com.example.interceptor.filter.LoggingFilter;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FilterConfiguration {
    @Bean
    public FilterRegistrationBean<AuthorizationFilter> authorizationFilter(){
        FilterRegistrationBean<AuthorizationFilter> registrationBean= new FilterRegistrationBean<>();
        registrationBean.setFilter(new AuthorizationFilter());
        registrationBean.addUrlPatterns("/test/api/*");
        registrationBean.setOrder(2);
        return registrationBean;
    }
    @Bean
    public FilterRegistrationBean<LoggingFilter> loggingFilter(){
        FilterRegistrationBean<LoggingFilter> filterRegistrationBean= new FilterRegistrationBean<>();
        filterRegistrationBean.setFilter(new LoggingFilter());
        filterRegistrationBean.addUrlPatterns("/test/api/*");
        filterRegistrationBean.setOrder(1);
        return filterRegistrationBean;
    }
}
