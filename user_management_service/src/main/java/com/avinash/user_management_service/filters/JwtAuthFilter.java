package com.avinash.user_management_service.filters;

import com.avinash.user_management_service.entities.User;
import com.avinash.user_management_service.services.JwtService;
import com.avinash.user_management_service.services.UserService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class JwtAuthFilter extends OncePerRequestFilter {

    private final JwtService jwtService;
    private final UserService userService;

    // 1️⃣ Skip filter for public endpoints like login, register, etc.
    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) throws ServletException {
        String path = request.getServletPath();
        return path.startsWith("/auth") || path.startsWith("/public") || path.equals("/home.html") || path.equals("/error");
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws IOException, ServletException {
        try {
            final String requestTokenHeader = request.getHeader("Authorization");

            // 2️⃣ Validate token format
            if (requestTokenHeader == null || !requestTokenHeader.startsWith("Bearer ")) {
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                response.getWriter().write("Missing or invalid Authorization header");
                return;
            }

            // 3️⃣ Extract token safely
            String token = requestTokenHeader.substring(7).trim();
            Long userId = jwtService.getUserIdFromToken(token);

            if (userId != null && SecurityContextHolder.getContext().getAuthentication() == null) {
                User user = userService.getUserById(userId);

                // 4️⃣ Set user in Spring Security context
                UsernamePasswordAuthenticationToken authenticationToken =
                        new UsernamePasswordAuthenticationToken(user, null, user.getAuthorities());

                authenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                SecurityContextHolder.getContext().setAuthentication(authenticationToken);
                request.setAttribute("user", user);
            }

            // 5️⃣ Continue filter chain
            filterChain.doFilter(request, response);

        } catch (Exception ex) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write("Invalid token: " + ex.getMessage());
        }
    }
}










//Interceptor-Flow = >
//Client Request → DispatcherServlet → JWTInterceptor.preHandle() → SecurityFilterChain (roles/authority) → Controller


//JWTAuthFliterFlow
//Client Request → DispatcherServlet ->  SecurityFilterChain (roles/authority) -> JwtAuthFlow -> Controller