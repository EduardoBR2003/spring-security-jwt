package com.ifgoiano.springsecurityjwt.controller;

import com.ifgoiano.springsecurityjwt.dto.LoginRequest;
import com.ifgoiano.springsecurityjwt.dto.LoginResponse;
import com.ifgoiano.springsecurityjwt.security.JwtUtil;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final JwtUtil jwtUtil;

    public AuthController(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        // Autenticação simples e hardcoded focada na demonstração do seminário
        
        // Exemplo 1: Autenticação de Usuário
        if ("admin".equals(request.getUsername()) && "senha123".equals(request.getPassword())) {
            String token = jwtUtil.generateToken(request.getUsername());
            return ResponseEntity.ok(new LoginResponse(token));
        } 
        
        // Exemplo 2: Autenticação de Dispositivo (Máquina)
        else if ("dispositivo1".equals(request.getUsername()) && "tokenDispositivo".equals(request.getPassword())) {
            String token = jwtUtil.generateToken(request.getUsername());
            return ResponseEntity.ok(new LoginResponse(token));
        }

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Credenciais inválidas");
    }
}
