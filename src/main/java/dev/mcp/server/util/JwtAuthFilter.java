//package dev.mcp.server.util;
//
//import jakarta.servlet.FilterChain;
//import jakarta.servlet.ServletException;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.http.MediaType;
//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import org.springframework.security.core.context.SecurityContextHolder;
//import org.springframework.security.core.authority.SimpleGrantedAuthority;
//import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
//import org.springframework.stereotype.Component;
//import org.springframework.web.filter.OncePerRequestFilter;
//
//import java.io.IOException;
//import java.util.List;
//
//@Slf4j
//@Component
//@RequiredArgsConstructor
//public class JwtAuthFilter extends OncePerRequestFilter {
//
//    private final JwtUtil jwtUtil;
//
//    @Override
//    protected void doFilterInternal(
//            HttpServletRequest request,
//            HttpServletResponse response,
//            FilterChain filterChain
//    ) throws ServletException, IOException {
//
//        String path = request.getRequestURI();
//        log.info("Incoming request path: {}", path);
//
//        if (path.startsWith("/h2-console")) {
//            filterChain.doFilter(request, response);
//            return;
//        }
//
//        if (!path.startsWith("/mcp")) {
//            filterChain.doFilter(request, response);
//            return;
//        }
//
//        String authHeader = request.getHeader("Authorization");
//
//        if (authHeader == null) {
//            String tokenParam = request.getParameter("token");
//            if (tokenParam != null && !tokenParam.isEmpty()) {
//                authHeader = "Bearer " + tokenParam;
//                log.info("Using token from query param");
//            }
//        }
//
//        log.info("Authorization Header: {}", authHeader);
//
//        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
//            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
//            response.setContentType(MediaType.APPLICATION_JSON_VALUE);
//            response.getWriter().write("{\"error\":\"Missing or invalid Authorization header\"}");
//            return;
//        }
//
//        String token = authHeader.substring(7);
//
//        try {
//            if (!jwtUtil.validateToken(token)) {
//                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
//                response.setContentType(MediaType.APPLICATION_JSON_VALUE);
//                response.getWriter().write("{\"error\":\"Invalid or expired token\"}");
//                return;
//            }
//
//            String username = jwtUtil.getUsernameFromToken(token);
//            String role = jwtUtil.getRoleFromToken(token);
//
//            UsernamePasswordAuthenticationToken authentication =
//                    new UsernamePasswordAuthenticationToken(
//                            username,
//                            null,
//                            List.of(new SimpleGrantedAuthority("ROLE_" + role))
//                    );
//
//            authentication.setDetails(
//                    new WebAuthenticationDetailsSource().buildDetails(request)
//            );
//
//            SecurityContextHolder.getContext().setAuthentication(authentication);
//
//            log.info("Authenticated user: {} with role: {}", username, role);
//
//        } catch (Exception e) {
//            log.error("JWT processing failed: {}", e.getMessage());
//
//            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
//            response.setContentType(MediaType.APPLICATION_JSON_VALUE);
//            response.getWriter().write("{\"error\":\"Invalid token\"}");
//            return;
//        }
//
//        filterChain.doFilter(request, response);
//    }
//
//}