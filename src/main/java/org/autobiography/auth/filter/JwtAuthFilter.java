package org.autobiography.auth.filter;

import jakarta.annotation.Nullable;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.autobiography.auth.dto.UserAuthentication;
import org.autobiography.auth.service.BlacklistService;
import org.autobiography.auth.service.JwtService;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class JwtAuthFilter extends OncePerRequestFilter {
    private final JwtService jwtService;
    private final BlacklistService blacklist;

    @Override
    protected void doFilterInternal(
            @NonNull
            HttpServletRequest request,
            @NonNull
            HttpServletResponse response,
            @NonNull
            FilterChain filterChain
    ) throws ServletException, IOException {
        String token = extractToken(request);

        if (token == null || blacklist.exists(token))
            throw new HttpClientErrorException(HttpStatus.FORBIDDEN);

        long userId = this.jwtService.parseToken(token);

        SecurityContextHolder.getContext()
                .setAuthentication(new UserAuthentication(userId, token));

        filterChain.doFilter(request, response);
    }

    @Nullable
    private static String extractToken(HttpServletRequest request) {
        String authorization = request.getHeader("Authorization");

        if (authorization != null && authorization.startsWith("Bearer "))
            return authorization.substring(7);

        return null;
    }
}
