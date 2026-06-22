package com.superTerminais.terminaisBack.dto;

public class empresaDto {
    private String tipoPessoa; 
    private String perfil;
    private String nomeFantasia;
    private String razaoSocial;
    private String cnpj;
    private String cpf;
    private String nome;
    private String identificadorEstrangeiro;
    private String status = "aguardando aprovação"; 
    private Boolean faturamentoDireto;
    private String usuarioResponsavelId;

    public empresaDto() {
    }

   public String getTipoPessoa() { return tipoPessoa; }
    public void setTipoPessoa(String tipoPessoa) { this.tipoPessoa = tipoPessoa; }

    public String getPerfil() { return perfil; }
    public void setPerfil(String perfil) { this.perfil = perfil; }


    public String getNomeFantasia() { return nomeFantasia; }
    public void setNomeFantasia(String nomeFantasia) { this.nomeFantasia = nomeFantasia; }

    public String getRazaoSocial() { return razaoSocial; }
    public void setRazaoSocial(String razaoSocial) { this.razaoSocial = razaoSocial; }

    public String getCnpj() { return cnpj; }
    public void setCnpj(String cnpj) { this.cnpj = cnpj; }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getIdentificadorEstrangeiro() { return identificadorEstrangeiro; }
    public void setIdentificadorEstrangeiro(String identificadorEstrangeiro) { this.identificadorEstrangeiro = identificadorEstrangeiro;}
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Boolean getFaturamentoDireto() { return faturamentoDireto; }
    public void setFaturamentoDireto(Boolean faturamentoDireto) { this.faturamentoDireto = faturamentoDireto; }

    public String getUsuarioResponsavelId() { return usuarioResponsavelId; }
    public void setUsuarioResponsavelId(String usuarioResponsavelId) { this.usuarioResponsavelId = usuarioResponsavelId; }
}
