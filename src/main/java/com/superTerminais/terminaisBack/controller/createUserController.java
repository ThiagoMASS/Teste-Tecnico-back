package com.superTerminais.terminaisBack.controller;


import com.superTerminais.terminaisBack.dto.userDto;
import com.superTerminais.terminaisBack.model.usuario;
import com.superTerminais.terminaisBack.service.createUserService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/usuarios")
@CrossOrigin(origins = "http://localhost:5173")
public class createUserController {

    private final createUserService createUserService;

    public createUserController(createUserService createUserService) {
        this.createUserService = createUserService;
    }

    @PostMapping("/criar")
    public ResponseEntity<Object> criarUsuario(@RequestBody userDto userDto) {
        try {
            usuario usuarioCriado = createUserService.criarUsuario(userDto);
            
            return ResponseEntity.status(HttpStatus.CREATED).body(usuarioCriado);
        } catch (RuntimeException e) {
             return ResponseEntity.badRequest().body(e.getMessage());
        }
      
    }

    @GetMapping("/listar")
    public ResponseEntity<Object> listarUsuarios() {
        return ResponseEntity.ok(createUserService.listarUsuarios());
    }
    
}
