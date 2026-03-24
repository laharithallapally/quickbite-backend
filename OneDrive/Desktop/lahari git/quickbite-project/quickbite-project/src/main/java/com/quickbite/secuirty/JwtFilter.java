package com.quickbite.secuirty;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.ArrayList;


@Component
public class JwtFilter extends OncePerRequestFilter {

    @Autowired
    private  CustomerUserDetailsService userDetailsService;

    @Autowired
    private JwtUtil jwtUtil;
    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        String authHeader = request.getHeader("Authorization");
        String token = null;
        String username = null;

        try {
            if (authHeader != null && authHeader.startsWith("Bearer ")) {
                token = authHeader.substring(7);
                // This is where most errors happen (Expired, Malformed, Signature mismatch)
                username = jwtUtil.extractUsername(token);
            }
            if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
                // 1. Load the actual UserDetails object using your service
                UserDetails userDetails = userDetailsService.loadUserByUsername(username);

                // 2. Use the version of validateToken that takes (token, userDetails)
                if (jwtUtil.validateToken(token, userDetails)) {

                    // 3. PASS THE userDetails OBJECT HERE (this is the key fix)
                    UsernamePasswordAuthenticationToken authToken =
                            new UsernamePasswordAuthenticationToken(
                                    userDetails,
                                    null,
                                    userDetails.getAuthorities()
                            );

                    authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

                    // 4. Set the authentication in the context
                    SecurityContextHolder.getContext().setAuthentication(authToken);
                }
            }

        } catch (Exception e) {
            // Log the error so you can see it in the console, but don't stop the filter chain
            System.out.println("JWT Authentication failed: " + e.getMessage());
        }

        // Always call this at the end!
        // If the try block fails, the user remains "null" in the SecurityContext,
        // and Spring Security will naturally reject them if the endpoint is protected.
        filterChain.doFilter(request, response);
    }


    }

