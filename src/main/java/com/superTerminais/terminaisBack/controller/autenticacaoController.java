package com.superTerminais.terminaisBack.controller;

import com.superTerminais.terminaisBack.dto.loginRequestDto;
import com.superTerminais.terminaisBack.service.autenticacaoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "http://localhost:5173")

public class autenticacaoController {

    private final autenticacaoService autenticacaoService;

    public autenticacaoController(autenticacaoService autenticacaoService) {
        this.autenticacaoService = autenticacaoService;
    }

    @PostMapping("/login")
    
    public ResponseEntity<String> login(@RequestBody loginRequestDto dados) {
     
        boolean sucesso = autenticacaoService.autenticar(dados.email(), dados.password(),dados.tipoUsuario());

        if (sucesso) {
            return ResponseEntity.ok("Login bem-sucedido");
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Credenciais inválidas");
        }
    }
}
