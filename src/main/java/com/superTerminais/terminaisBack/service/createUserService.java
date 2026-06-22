package com.superTerminais.terminaisBack.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.superTerminais.terminaisBack.dto.userDto;
import com.superTerminais.terminaisBack.model.usuario;

@Service
public class createUserService {
     private final List<usuario> bancoDeDadosSimulado = new ArrayList<>();
    private Long proximoId = 1L;

    public usuario criarUsuario(userDto userDto) {


        for (usuario u : bancoDeDadosSimulado) {
            if (u.getEmail().equalsIgnoreCase(userDto.email())) {
                throw new RuntimeException("Este e-mail já está cadastrado!");
            }
        }
    

        usuario novoUsuario = new usuario(userDto.nome(), userDto.email(), userDto.password(), userDto.tipoUsuario());
    
        novoUsuario.setId(proximoId++);
        
        bancoDeDadosSimulado.add(novoUsuario);
        System.out.println("Usuário cadastrado com sucesso! ID: " + novoUsuario.getId()); 
        return novoUsuario;
    }

    public Optional<usuario> encontrarUsuarioPorEmail(String email) {
        return bancoDeDadosSimulado.stream()
                .filter(u -> u.getEmail().equalsIgnoreCase(email))
                .findFirst();
    }

    public List<usuario> listarUsuarios() {
        return this.bancoDeDadosSimulado;
    }

}
