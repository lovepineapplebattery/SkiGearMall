package com.skigear.mall.config;

import com.skigear.mall.common.Constants;
import com.skigear.mall.exception.BusinessException;
import com.skigear.mall.util.JwtUtil;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class AuthInterceptor implements HandlerInterceptor {
    private final JwtUtil jwtUtil;

    public AuthInterceptor(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        String method = request.getMethod();
        String uri = request.getRequestURI();
        if ("OPTIONS".equalsIgnoreCase(method) || isPublicApi(method, uri)) {
            return true;
        }

        String authorization = request.getHeader("Authorization");
        if (authorization == null || !authorization.startsWith("Bearer ")) {
            throw new BusinessException(401, "请先登录");
        }

        try {
            Claims claims = jwtUtil.parseToken(authorization.substring(7));
            Long userId = Long.valueOf(claims.getSubject());
            String username = claims.get("username", String.class);
            Integer role = claims.get("role", Integer.class);
            if (uri.startsWith("/api/admin") && role != Constants.ROLE_ADMIN) {
                throw new BusinessException(403, "无后台访问权限");
            }
            UserContext.set(new LoginUser(userId, username, role));
            return true;
        } catch (BusinessException e) {
            throw e;
        } catch (Exception e) {
            throw new BusinessException(401, "登录已过期，请重新登录");
        }
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) {
        UserContext.clear();
    }

    private boolean isPublicApi(String method, String uri) {
        return uri.equals("/api/user/login")
                || uri.equals("/api/user/register")
                || uri.equals("/api/admin/login")
                || ("GET".equalsIgnoreCase(method) && uri.equals("/api/categories"))
                || ("GET".equalsIgnoreCase(method) && uri.startsWith("/api/products"))
                || uri.startsWith("/error")
                || uri.equals("/")
                || uri.startsWith("/index")
                || uri.startsWith("/static")
                || uri.startsWith("/favicon");
    }
}
