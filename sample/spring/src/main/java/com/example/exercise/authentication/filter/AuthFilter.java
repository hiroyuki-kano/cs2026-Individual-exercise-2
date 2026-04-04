package com.example.exercise.authentication.filter;

import java.io.IOException;

import com.example.exercise.authentication.service.UserService;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class AuthFilter implements Filter {

  UserService userService;

  public AuthFilter(UserService userService) {
    this.userService = userService;
  }

  @Override
  public void doFilter(ServletRequest request,
      ServletResponse response,
      FilterChain chain) throws IOException, ServletException {

    HttpServletRequest httpRequest = (HttpServletRequest) request;
    HttpServletResponse httpResponse = (HttpServletResponse) response;

    String authHeader = httpRequest.getHeader("Authorization");
    if (authHeader == null || !authHeader.startsWith("Bearer ")) {
      httpResponse.setStatus(403);
      return;
    } else {
      int index = authHeader.indexOf(" ");
      if (index != -1 && userService.verifyToken(authHeader.substring(index + 1))) {
        chain.doFilter(httpRequest, httpResponse);
      } else {
        httpResponse.setStatus(403);
        return;
      }
    }
  }
}