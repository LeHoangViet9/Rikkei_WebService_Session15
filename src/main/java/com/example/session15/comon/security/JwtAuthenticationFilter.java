package com.example.session15.comon.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {
    private final JwtTokenProvider jwtTokenProvider;
    private final UserDetailsService userDetailsService;
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        try {
            String jwt=getJwtFromRequest(request);
            if(jwt!=null&&jwtTokenProvider.validateToken(jwt)) {
                String user=jwtTokenProvider.getUsernameFromToken(jwt);
                CustomUserDetail userDetail= (CustomUserDetail) userDetailsService.loadUserByUsername(user);
                Authentication authentication=new UsernamePasswordAuthenticationToken(userDetail,null,userDetail.getAuthorities());
                SecurityContextHolder.getContext().setAuthentication(authentication);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        filterChain.doFilter(request,response);

    }

    private String getJwtFromRequest(HttpServletRequest req) throws Exception {
        String bearerToken=req.getHeader("Authorization");

        if (bearerToken==null || bearerToken.isBlank() || !bearerToken.startsWith("Bearer ")) {
            return null;
        }

            return bearerToken.substring(7);
    }
}
