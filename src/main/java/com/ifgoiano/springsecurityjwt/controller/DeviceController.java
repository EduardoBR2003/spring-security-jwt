package com.ifgoiano.springsecurityjwt.controller;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/device")
public class DeviceController {

    @GetMapping("/data")
    public String getDeviceData(Authentication authentication) {
        // 'authentication.getName()' retornará o username extraído do Token JWT
        String currentUser = authentication.getName();
        
        return "Conexão Segura Estabelecida.\n" +
               "Dados sensíveis ou comandos de dispositivo acessados por: " + currentUser + "\n" +
               "Autenticação via Token JWT validada com sucesso!";
    }
}
