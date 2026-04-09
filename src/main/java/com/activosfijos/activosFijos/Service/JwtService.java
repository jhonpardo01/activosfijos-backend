package com.activosfijos.activosFijos.Service;

import com.activosfijos.activosFijos.Model.adminUsuario;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Date;

@Service
public interface JwtService {

    String generateToken(adminUsuario usuario);
}
