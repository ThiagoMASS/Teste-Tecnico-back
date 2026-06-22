package com.superTerminais.terminaisBack.controller;

import com.superTerminais.terminaisBack.dto.empresaDto;
import com.superTerminais.terminaisBack.model.empresa;
import com.superTerminais.terminaisBack.service.createEmpresaService;
import com.superTerminais.terminaisBack.service.autenticacaoService;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;


@RestController
@RequestMapping("/empresas")
@CrossOrigin(origins = "http://localhost:5173")

public class createEmpresaController {
    
    private final createEmpresaService createEmpresaService;
    private final autenticacaoService autenticacaoService;

    public createEmpresaController(createEmpresaService createEmpresaService, autenticacaoService autenticacaoService) {
        this.createEmpresaService = createEmpresaService;
        this.autenticacaoService = autenticacaoService;
    }

    @PostMapping(value = "/criar", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Object> criarEmpresa(
        @RequestHeader(value = "X-User-Type", required = false) String userType,
        @ModelAttribute empresaDto empresaDto,
        @RequestParam(value = "arquivo", required = false) MultipartFile arquivo
    ) {
        if (userType != null) {
            autenticacaoService.setTipoUsuarioLogado(userType);
        }
        try {
            empresa empresaCriada = createEmpresaService.criarEmpresa(empresaDto, arquivo);
            return ResponseEntity.status(HttpStatus.CREATED).body(empresaCriada);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    @GetMapping("/listar")
    public ResponseEntity<Object> listarEmpresas() {
        return ResponseEntity.ok(createEmpresaService.listarEmpresas());
    }


    @PutMapping(value = "/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE) 
    public ResponseEntity<Object> atualizarEmpresa(
        @RequestHeader(value = "X-User-Type", required = false) String userType,
        @PathVariable Long id, 
        @ModelAttribute empresaDto empresaDto,
        @RequestParam(value = "arquivo", required = false) MultipartFile arquivo
    ) {
        if (userType != null) {
            autenticacaoService.setTipoUsuarioLogado(userType);
        }
        try {
            empresa empresaEditada = createEmpresaService.atualizarEmpresa(id, empresaDto, arquivo);
            return ResponseEntity.ok(empresaEditada);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/atualizarStatus/{id}")
    public ResponseEntity<Object> atualizarStatus(@PathVariable Long id, @RequestBody Map<String, String> statusMap) {
        try {
            String status = statusMap.get("status");
            empresa empresaAtualizada = createEmpresaService.atualizarStatus(id, status);
            return ResponseEntity.ok(empresaAtualizada + "Status atualizado com sucesso!");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    } 
    @DeleteMapping("/deletar/{id}")
    public ResponseEntity<Object> deletarEmpresa(@PathVariable Long id) {
        try {
            createEmpresaService.excluirEmpresa(id);
            return ResponseEntity.ok("Empresa deletada com sucesso!");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
