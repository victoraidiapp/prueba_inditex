package com.inditex.pricesms.infrastructure.config;

import lombok.extern.slf4j.Slf4j;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.UUID;

/**
 * Interceptor para agregar Request ID al contexto de logging (MDC - Mapped Diagnostic Context).
 * Esto permite que todos los logs de una solicitud contengan el mismo ID para trazabilidad.
 */
@Slf4j
@Component
public class RequestIdInterceptor implements HandlerInterceptor {

    private static final String REQUEST_ID_HEADER = "X-Request-Id";
    private static final String REQUEST_ID_MDC_KEY = "requestId";

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        String requestId = request.getHeader(REQUEST_ID_HEADER);
        
        if (requestId == null || requestId.isEmpty()) {
            requestId = UUID.randomUUID().toString();
        }
        
        MDC.put(REQUEST_ID_MDC_KEY, requestId);
        response.addHeader(REQUEST_ID_HEADER, requestId);
        
        log.info("Request iniciado: {} {}", request.getMethod(), request.getRequestURI());
        
        return true;
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) {
        if (ex != null) {
            log.error("Request finalizado con error: {} {}", request.getMethod(), request.getRequestURI(), ex);
        } else {
            log.info("Request finalizado: {} {} - Status: {}", 
                request.getMethod(), request.getRequestURI(), response.getStatus());
        }
        
        MDC.clear();
    }
}
