package com.activosfijos.activosFijos.Controller;

import com.activosfijos.activosFijos.Dto.LoginRequestDto;
import com.activosfijos.activosFijos.Service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
public class AuthContoller {

    @Autowired
    private AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequestDto dto){

        String token = authService.login(dto);

        return ResponseEntity.ok(token);
    }

}
