package com.api.config;

import io.github.bucket4j.Bandwidth;
import io.github.bucket4j.Bucket;
import io.github.bucket4j.Refill;
import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class RateLimitingConfig implements Filter {

    private final Map<String, Bucket> buckets = new ConcurrentHashMap<>();
    private Bucket createNewBucket() {
        Bandwidth limit = Bandwidth.classic(5, Refill.greedy(5, Duration.ofMinutes(1)));
        return Bucket.builder().addLimit(limit).build();
    }
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        Filter.super.init(filterConfig);
    }

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse response = (HttpServletResponse) servletResponse;
        String clientIp = request.getRemoteAddr();
        String path    = request.getRequestURI();
        Bucket bucket = buckets.computeIfAbsent(clientIp, k -> createNewBucket());
        if (path.startsWith("/swagger-ui") || path.startsWith("/v3/api-docs") || path.startsWith("/swagger-resources")) {
            filterChain.doFilter(request, response);
            return;
        }
        if (bucket.tryConsume(1)) {
            System.out.println("IP : "+ clientIp + " : Allowed ");
            response.setHeader("X-RateLimit-Limit", "5");
            response.setHeader("X-RateLimit-Remaining", String.valueOf(bucket.getAvailableTokens()));
            filterChain.doFilter(request, response);
        } else {
            System.out.println("IP : "+ clientIp + " : Blocked ");
            response.setStatus(429);
            response.getWriter().write("{\"error\": \"Rate limit exceeded. Try again later.\"}");
        }
    }

    @Override
    public void destroy() {
        Filter.super.destroy();
    }
}
