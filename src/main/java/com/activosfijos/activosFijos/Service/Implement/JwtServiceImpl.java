package com.activosfijos.activosFijos.Service.Implement;

import com.activosfijos.activosFijos.Model.adminUsuario;
import com.activosfijos.activosFijos.Service.JwtService;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Date;

@Service
public class JwtServiceImpl implements JwtService {

    private final Key SECRET_KEY = Keys.hmacShaKeyFor(
            "CLAVE_SECRETA_ACTIVOSFIJOS_CLAVE_SECRETA_ACTIVOSFIJOS".getBytes()
    );

    public String generateToken(adminUsuario usuario){
        return Jwts.builder()
                .setSubject(usuario.getUsername())
                .claim("idRol", usuario.getRol().getId())
                .claim("rol","ROLE_" + usuario.getRol().getDescripcion())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis()+(1000 * 60 * 60)))
                .signWith(SECRET_KEY)
                .compact();
    }

}
