package com.superTerminais.terminaisBack.service;

import com.superTerminais.terminaisBack.model.usuario;

import com.superTerminais.terminaisBack.service.createUserService;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service

public class autenticacaoService {
    
    private final createUserService createUserService;

    public autenticacaoService(createUserService createUserService) {
        this.createUserService = createUserService;
    }

    private String tipoUsuarioLogado = "";


    public boolean autenticar(String email, String password, String tipoUsuario) {
        
        Optional<usuario> usuarioOpt = createUserService.encontrarUsuarioPorEmail(email);

        if(usuarioOpt.isEmpty()) {
            System.out.println("nenhum usuario encontrado com o email: " + email);
            return false; 
        }
        if(tipoUsuario.equals("externo")) {
            System.out.println("Usuario externo acesso somente a cadastro de empresa, email: " + email);
            
        }
        tipoUsuarioLogado = tipoUsuario;
        usuario usuario = usuarioOpt.get();

        String senhaArmazenada = usuario.getPassword();

        if (!senhaArmazenada.equals(password)) {
            System.out.println("Senha incorreta para o email: " + email);
            return false;
        }

        if (!usuario.getTipoUsuario().equals(tipoUsuario)) {
            System.out.println("Tipo de usuário incorreto para o email: " + email);
            return false;
        }

        return true;

          
    }


    public String getTipoUsuarioLogado() {
        return this.tipoUsuarioLogado;
    }

    public void setTipoUsuarioLogado(String tipoUsuarioLogado) {
        this.tipoUsuarioLogado = tipoUsuarioLogado;
    }
}
