package com.example.exercise.authentication.filter;

import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.example.exercise.authentication.service.UserService;

//チャレンジ：下記のアノテーションを有効にするとHTTPリクエストのヘッダーにtokenを付ける必要が出てきます。
//@Configuration
public class FilterConfig {
  @Bean
  public FilterRegistrationBean<AuthFilter> authFilterConfig(UserService userService) {
    FilterRegistrationBean<AuthFilter> bean = new FilterRegistrationBean<>();

    bean.setFilter(new AuthFilter(userService));

    bean.addUrlPatterns("/api/todos");
    bean.addUrlPatterns("/api/todos/*");
    bean.setOrder(1);
    return bean;
  }
}