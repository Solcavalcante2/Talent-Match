package com.metroform.talentmatch.controller;

import com.metroform.talentmatch.model.Usuario;
import com.metroform.talentmatch.service.LoginService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/login")
public class LoginController {

    private final LoginService loginService;

    public LoginController(LoginService loginService) {
        this.loginService = loginService;
    }

    @PostMapping
    public ResponseEntity<?> login(@RequestBody Map<String, String> dados) {
        Optional<Usuario> usuario = loginService.autenticar(dados.get("email"), dados.get("senha"));
        if (usuario.isPresent()) {
            return ResponseEntity.ok(usuario.get());
        }
        return ResponseEntity.status(401).body("Email ou senha inválidos");
    }

    @PostMapping("/cadastro")
    public Usuario cadastrar(@RequestBody Usuario usuario) {
        return loginService.cadastrar(usuario);
    }
}