package br.com.NoctisTI.Invecta.controller;

import br.com.NoctisTI.Invecta.dto.AuthRequest;
import br.com.NoctisTI.Invecta.dto.AuthResponse;
import br.com.NoctisTI.Invecta.dto.RegisterRequest;
import br.com.NoctisTI.Invecta.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public AuthResponse register(@Valid @RequestBody RegisterRequest request) {
        return authService.register(request);
    }

    @PostMapping("/login")
    public AuthResponse login(@Valid @RequestBody AuthRequest request) {
        return authService.login(request);
    }
}
