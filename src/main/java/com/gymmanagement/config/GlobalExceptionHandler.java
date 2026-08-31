package com.gymmanagement.config;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.view.RedirectView;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public Object handleError(Exception ex, HttpServletRequest request) {
        String uri = request.getRequestURI();

        if (uri.startsWith("/member/")) {
            return new RedirectView("/member/dashboard");
        }
        if (uri.startsWith("/admin/")) {
            return new RedirectView("/admin/dashboard");
        }
        return new RedirectView("/");
    }
}
