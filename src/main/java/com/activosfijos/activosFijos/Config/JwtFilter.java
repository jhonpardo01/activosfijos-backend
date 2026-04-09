package com.activosfijos.activosFijos.Config;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.security.Key;
import java.util.Collections;

@Component
public class JwtFilter extends OncePerRequestFilter {

    // Clave secreta para firmar y validar tokens
    private final Key SECRET_KEY = Keys.hmacShaKeyFor(
            "CLAVE_SECRETA_ACTIVOSFIJOS_CLAVE_SECRETA_ACTIVOSFIJOS".getBytes()
    );

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {

        // 1 Obtener el header Authorization
        String authHeader = request.getHeader("Authorization");

        if (authHeader != null && authHeader.startsWith("Bearer ")) {

            String token = authHeader.substring(7); // quitar "Bearer "

            try {
                //  2 Decodificar y validar el token JWT
                Claims claims = Jwts.parserBuilder()
                        .setSigningKey(SECRET_KEY)
                        .build()
                        .parseClaimsJws(token)
                        .getBody();

                // 3 Obtener datos del token
                String username = claims.getSubject(); // username
                String rol = claims.get("rol", String.class); // rol con "ROLE_..."

                // 4 Crear objeto de autenticación con Spring Security
                UsernamePasswordAuthenticationToken auth =
                        new UsernamePasswordAuthenticationToken(
                                username,
                                null,
                                Collections.singletonList(new SimpleGrantedAuthority(rol))
                        );

                // 5 Asignar detalles de la request
                auth.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

                // 6 Guardar la autenticación en el contexto de Spring Security
                SecurityContextHolder.getContext().setAuthentication(auth);

            } catch (Exception e) {
                System.out.println("JWT inválido: " + e.getMessage());
            }
        }

        // 7 Continuar con la cadena de filtros
        filterChain.doFilter(request, response);
    }
}