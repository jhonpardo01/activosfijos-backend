package com.activosfijos.activosFijos.Service.Implement;

import com.activosfijos.activosFijos.Dao.adminUsuarioDao;
import com.activosfijos.activosFijos.Dto.LoginRequestDto;
import com.activosfijos.activosFijos.Model.adminUsuario;
import com.activosfijos.activosFijos.Service.AuthService;
import com.activosfijos.activosFijos.Service.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    private adminUsuarioDao usuarioDao;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtService jwtService;

    @Override
    public String login(LoginRequestDto dto){

        adminUsuario usuario = usuarioDao.findByUsername(dto.getUsername())
                .orElseThrow(() -> new RuntimeException("Usuario no existe"));

        if(!passwordEncoder.matches(dto.getPassword(), usuario.getPassword())){
            throw new RuntimeException("Password incorrecta");
        }

        return jwtService.generateToken(usuario);
    }
}
