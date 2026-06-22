package com.superTerminais.terminaisBack.service;


import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import com.superTerminais.terminaisBack.dto.empresaDto;
import com.superTerminais.terminaisBack.dto.loginRequestDto;
import com.superTerminais.terminaisBack.model.empresa;
import com.superTerminais.terminaisBack.repository.EmpresaRepository;
import com.superTerminais.terminaisBack.service.autenticacaoService;

@Service

public class createEmpresaService {

    @Autowired
    private EmpresaRepository empresaRepository;

    // private final List<empresa> bancoDeDadosSimulado = new ArrayList<>();
    // private Long proximoId = 1L;

    private final autenticacaoService autenticacaoService;
    public createEmpresaService(autenticacaoService autenticacaoService) {
        this.autenticacaoService = autenticacaoService;
    }


    public empresa criarEmpresa(empresaDto empresaDto, MultipartFile arquivo) {
    
    
    if (empresaDto.getPerfil() == null || empresaDto.getPerfil().trim().isEmpty()) {
        throw new RuntimeException("Selecione um perfil para a empresa [FE07]"); // [cite: 86]
    }

   
    String tipoUsuarioLogado = autenticacaoService.getTipoUsuarioLogado();
    empresa novaEmpresa = null;

    
    if (empresaDto.getTipoPessoa().equalsIgnoreCase("JURIDICA")) {
        
        if (empresaDto.getRazaoSocial() == null || empresaDto.getRazaoSocial().trim().isEmpty() ||
            empresaDto.getNomeFantasia() == null || empresaDto.getNomeFantasia().trim().isEmpty()) {
            throw new RuntimeException("Razão Social e Nome Fantasia são obrigatórios para Pessoa Jurídica."); // [cite: 17]
        }
        
        
        if (empresaDto.getCnpj() == null || empresaDto.getCnpj().replaceAll("\\D", "").length() != 14) {
            throw new RuntimeException("CNPJ inválido. Deve conter 14 dígitos [FE02]"); // [cite: 75]
        }

        novaEmpresa = empresa.criarPessoaJuridica(
              empresaDto.getCnpj(), 
            empresaDto.getRazaoSocial(), 
            empresaDto.getNomeFantasia(), 
            empresaDto.getPerfil()
        );


    } else if (empresaDto.getTipoPessoa().equalsIgnoreCase("FISICA")) {
        
        if (empresaDto.getNome() == null || empresaDto.getNome().trim().isEmpty() ||
            empresaDto.getNomeFantasia() == null || empresaDto.getNomeFantasia().trim().isEmpty()) {
            throw new RuntimeException("Nome e Nome Fantasia são obrigatórios para Pessoa Física."); 
        }

    
        if (empresaDto.getCpf() == null || empresaDto.getCpf().replaceAll("\\D", "").length() != 11) {
            throw new RuntimeException("CPF inválido. Deve conter 11 dígitos [FE03]"); 
        }

        novaEmpresa = empresa.criarPessoaFisica(
            empresaDto.getCpf(), 
            empresaDto.getNome(), 
            empresaDto.getPerfil(), 
            empresaDto.getNomeFantasia()
        );

    
    } else if (empresaDto.getTipoPessoa().equalsIgnoreCase("ESTRANGEIRA")) {
       
        if (empresaDto.getRazaoSocial() == null || empresaDto.getRazaoSocial().trim().isEmpty() ||
            empresaDto.getIdentificadorEstrangeiro() == null || empresaDto.getIdentificadorEstrangeiro().trim().isEmpty() ||
            empresaDto.getNomeFantasia() == null || empresaDto.getNomeFantasia().trim().isEmpty()) {
            throw new RuntimeException("Razão Social, Identificador Estrangeiro e Nome Fantasia são obrigatórios para Empresa Estrangeira."); // [cite: 46, 47, 48]
        }

        novaEmpresa = empresa.criarPessoaEstrangeira(
            empresaDto.getNome(), // Atenção: Se sua classe usa Nome ou Razão Social aqui, valide de acordo.
            empresaDto.getIdentificadorEstrangeiro(), 
            empresaDto.getPerfil(), 
            empresaDto.getRazaoSocial()
        );
        
    } else {
        throw new RuntimeException("Tipo de pessoa inválido! Deve ser 'JURIDICA', 'FISICA' ou 'ESTRANGEIRA'.");
    }

    
    if (tipoUsuarioLogado != null && tipoUsuarioLogado.equalsIgnoreCase("interno")) {
        if (empresaDto.getUsuarioResponsavelId() == null) {
            throw new RuntimeException("O usuário responsável é obrigatório para cadastro realizado por usuário interno.");
        }
        novaEmpresa.setStatus("aprovada"); 
    } else {
        novaEmpresa.setStatus("aguardando aprovação"); 
    }

    novaEmpresa.setFaturamentoDireto(empresaDto.getFaturamentoDireto() != null ? empresaDto.getFaturamentoDireto() : false);
    if (empresaDto.getUsuarioResponsavelId() != null) {
        novaEmpresa.setUsuarioResponsavelId(String.valueOf(empresaDto.getUsuarioResponsavelId()));
    } else {
        novaEmpresa.setUsuarioResponsavelId(null);
    }
    
    if (arquivo != null && !arquivo.isEmpty()) {
        try {
            String folder = "uploads/";
            java.io.File uploadDir = new java.io.File(folder);
            if (!uploadDir.exists()) {
                uploadDir.mkdirs();
            }
            String fileName = System.currentTimeMillis() + "_" + arquivo.getOriginalFilename();
            java.io.File dest = new java.io.File(uploadDir, fileName);
            arquivo.transferTo(dest);
            novaEmpresa.setDocumentoComprovatorioPath(dest.getAbsolutePath());
        } catch (Exception e) {
            System.err.println("Erro ao salvar arquivo: " + e.getMessage());
        }
    }

    empresaRepository.save(novaEmpresa);
    
    System.out.println("Empresa criada com sucesso. ID: " + novaEmpresa.getId() + " | Status: " + novaEmpresa.getStatus());
    return novaEmpresa;
}
    
    public List<empresa> listarEmpresas() {
        return empresaRepository.findAll();
    }
    
    public empresa atualizarEmpresa(Long id, empresaDto empresaDto, MultipartFile arquivo) {
    
   
    empresa empresaExistente = empresaRepository.findById(id)
    .orElseThrow(() -> new RuntimeException("Empresa com ID " + id + " não encontrada."));
    
    if (empresaExistente == null) {
        throw new RuntimeException("Empresa com ID " + id + " não encontrada.");
    }

    
    if (empresaDto.getPerfil() == null || empresaDto.getPerfil().trim().isEmpty()) {
        throw new RuntimeException("Selecione um perfil para a empresa [FE07]");
    }
    empresaExistente.setPerfil(empresaDto.getPerfil());

   
    String tipoPessoa = empresaDto.getTipoPessoa() != null ? empresaDto.getTipoPessoa() : "JURIDICA"; 
    
    if (tipoPessoa.equalsIgnoreCase("JURIDICA")) {
       
        if (empresaDto.getRazaoSocial() == null || empresaDto.getRazaoSocial().trim().isEmpty() ||
            empresaDto.getNomeFantasia() == null || empresaDto.getNomeFantasia().trim().isEmpty()) {
            throw new RuntimeException("Razão Social e Nome Fantasia são obrigatórios para Pessoa Jurídica.");
        }
        
        if (empresaDto.getCnpj() == null || empresaDto.getCnpj().replaceAll("\\D", "").length() != 14) {
            throw new RuntimeException("CNPJ inválido. Deve conter 14 dígitos [FE02]");
        }
        
        
        empresaExistente.setRazaoSocial(empresaDto.getRazaoSocial());
        empresaExistente.setNomeFantasia(empresaDto.getNomeFantasia());
        empresaExistente.setCnpj(empresaDto.getCnpj());

    } else if (tipoPessoa.equalsIgnoreCase("FISICA")) {
       
        if (empresaDto.getNome() == null || empresaDto.getNome().trim().isEmpty() ||
            empresaDto.getNomeFantasia() == null || empresaDto.getNomeFantasia().trim().isEmpty()) {
            throw new RuntimeException("Nome e Nome Fantasia são obrigatórios para Pessoa Física.");
        }

        
        if (empresaDto.getCpf() == null || empresaDto.getCpf().replaceAll("\\D", "").length() != 11) {
            throw new RuntimeException("CPF inválido. Deve conter 11 dígitos [FE03]");
        }

        
        empresaExistente.setNome(empresaDto.getNome());
        empresaExistente.setNomeFantasia(empresaDto.getNomeFantasia());
        empresaExistente.setCpf(empresaDto.getCpf());

    } else if (tipoPessoa.equalsIgnoreCase("ESTRANGEIRA")) {
        
        if (empresaDto.getRazaoSocial() == null || empresaDto.getRazaoSocial().trim().isEmpty() ||
            empresaDto.getIdentificadorEstrangeiro() == null || empresaDto.getIdentificadorEstrangeiro().trim().isEmpty() ||
            empresaDto.getNomeFantasia() == null || empresaDto.getNomeFantasia().trim().isEmpty()) {
            throw new RuntimeException("Razão Social, Identificador Estrangeiro e Nome Fantasia são obrigatórios.");
        }

        
        empresaExistente.setNome(empresaDto.getNome());
        empresaExistente.setIdentifcadorEtrangeiro(empresaDto.getIdentificadorEstrangeiro());
        empresaExistente.setRazaoSocial(empresaDto.getRazaoSocial());
        empresaExistente.setNomeFantasia(empresaDto.getNomeFantasia());
    }

    empresaExistente.setFaturamentoDireto(empresaDto.getFaturamentoDireto());
    if (empresaDto.getUsuarioResponsavelId() != null) {
        empresaExistente.setUsuarioResponsavelId(String.valueOf(empresaDto.getUsuarioResponsavelId()));
    } else {
        empresaExistente.setUsuarioResponsavelId(null);
    }

    if (arquivo != null && !arquivo.isEmpty()) {
        try {
            String folder = "uploads/";
            java.io.File uploadDir = new java.io.File(folder);
            if (!uploadDir.exists()) {
                uploadDir.mkdirs();
            }
            String fileName = System.currentTimeMillis() + "_" + arquivo.getOriginalFilename();
            java.io.File dest = new java.io.File(uploadDir, fileName);
            arquivo.transferTo(dest);
            empresaExistente.setDocumentoComprovatorioPath(dest.getAbsolutePath());
        } catch (Exception e) {
            System.err.println("Erro ao salvar arquivo na atualizacao: " + e.getMessage());
        }
    }
     
    System.out.println("Empresa ID " + id + " atualizada com sucesso! Status: " + empresaExistente.getStatus());
    return empresaRepository.saveAndFlush(empresaExistente);
}


     public empresa atualizarStatus(Long id, String status) {
    
    empresa emp = empresaRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Empresa com ID " + id + " não encontrada."));
    
    
    emp.setStatus(status);
    
    return empresaRepository.saveAndFlush(emp);
}
   public void excluirEmpresa(Long id) {
    if (!empresaRepository.existsById(id)) {
        throw new RuntimeException("Empresa não encontrada.");
    }
    empresaRepository.deleteById(id);
}
}
