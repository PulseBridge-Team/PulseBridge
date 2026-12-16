package com.pulsebridge.config;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class SessionAccessConfig implements WebMvcConfigurer {
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new HandlerInterceptor() {
            @Override
            public boolean preHandle(HttpServletRequest request, jakarta.servlet.http.HttpServletResponse response, Object handler) {
                String path = request.getRequestURI();
                if (!path.startsWith("/api/") || path.startsWith("/api/auth/")) return true;

                var session = request.getSession(false);
                if (session == null || session.getAttribute("userId") == null) {
                    throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Please log in to continue.");
                }

                boolean adminOnly = path.startsWith("/api/reports")
                        || (path.equals("/api/doctors") && "POST".equalsIgnoreCase(request.getMethod()))
                        || (path.equals("/api/camps") && "POST".equalsIgnoreCase(request.getMethod()))
                        || (path.matches("/api/camps/\\d+/registrations") && "GET".equalsIgnoreCase(request.getMethod()));
                if (adminOnly && !"ADMIN".equals(session.getAttribute("role"))) {
                    throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Administrator access required.");
                }
                return true;
            }
        });
    }
}
