package com.yzdtvbts.backend.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

/**
 * Korumalı API uçlarına yalnızca giriş yapmış kullanıcıların erişmesini sağlar.
 * Oturum yoksa 401 (Unauthorized) JSON yanıtı döner.
 */
@Component
public class AuthInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // CORS pre-flight isteklerine izin ver
        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            return true;
        }

        HttpSession session = request.getSession(false);
        Object userId = session != null ? session.getAttribute(SessionConstants.USER_ID) : null;

        if (userId == null) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.setContentType("application/json;charset=UTF-8");
            response.getWriter().write(
                    "{\"status\":401,\"error\":\"Unauthorized\"," +
                    "\"hata\":\"Bu işlem için giriş yapmalısınız.\"," +
                    "\"message\":\"Bu işlem için giriş yapmalısınız.\"}");
            return false;
        }
        return true;
    }
}
