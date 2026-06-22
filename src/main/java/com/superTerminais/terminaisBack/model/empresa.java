package com.superTerminais.terminaisBack.model;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "empresas")


public class empresa {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String tipoPessoa;
    private String cpf;
    private String cnpj;
    private String nomeFantasia; 
    private String razaoSocial;
    private String perfil;
    private String nome; 
    private String identifcadorEtrangeiro;
    private String status;
    private Boolean faturamentoDireto;
    private String usuarioResponsavelId;
    private String documentoComprovatorioPath;
   



    protected empresa() {
    }

    public static empresa criarPessoaFisica(String cpf, String nome,String perfil,String nomeFantasia) {

        if (cpf == null || cpf.isEmpty()) {
            throw new IllegalArgumentException("CPF é obrigatório"); // Garante a regra [cite: 31]
        }
        empresa empresa = new empresa();
        empresa.tipoPessoa = "Física";
        empresa.cpf = cpf;
        empresa.nome = nome;
        empresa.perfil = perfil;
        empresa.nomeFantasia = nomeFantasia;
        return empresa;
    }


     public static empresa criarPessoaJuridica(String cnpj, String razaoSocial, String nomeFantasia,String perfil) {

        if (cnpj == null || cnpj.isEmpty()) {
            throw new IllegalArgumentException("CNPJ é obrigatório"); // Garante a regra [cite: 31]
        }
        empresa empresa = new empresa();
        empresa.tipoPessoa = "Jurídica";
        empresa.cnpj = cnpj;
        empresa.razaoSocial = razaoSocial;
        empresa.nomeFantasia = nomeFantasia;
        empresa.perfil = perfil;
        return empresa;
    }

        public static empresa criarPessoaEstrangeira(String nome, String identificadorEtrangeiro,String perfil, String razaoSocial) {
    
            if (nome == null || nome.isEmpty()) {
                throw new IllegalArgumentException("Nome é obrigatório"); // Garante a regra [cite: 31]
            }
            if (identificadorEtrangeiro == null || identificadorEtrangeiro.isEmpty()) {
                throw new IllegalArgumentException("Identificador Estrangeiro é obrigatório"); // Garante a regra [cite: 31]
            }
            empresa empresa = new empresa();
            empresa.tipoPessoa = "Estrangeira";
            empresa.nome = nome;
            empresa.identifcadorEtrangeiro = identificadorEtrangeiro;
            empresa.perfil = perfil;
            empresa.razaoSocial = razaoSocial;
            return empresa;
        }

        public String getStatus() {
            return status;
        }
        public void setStatus(String status) {
            this.status = status;
        }
        public Long getId() {
            return id;
        }
        public void setId(Long id) {
            this.id = id;
        }
        public String getNomeFantasia() {
            return nomeFantasia;
        }
        public void setNomeFantasia(String nomeFantasia) {
            this.nomeFantasia = nomeFantasia;
        }
        
        public String getRazaoSocial() {
            return razaoSocial;
        }
        public void setRazaoSocial(String razaoSocial) {
            this.razaoSocial = razaoSocial;
        }


        public String getPerfil() {
            return perfil;
        }
        public void setPerfil(String perfil) {
            this.perfil = perfil;
        }

        public String getCpf() {
            return cpf;
        }
        public void setCpf(String cpf) {
            this.cpf = cpf;
        }

        public String getCnpj() {
            return cnpj;
        }
        public void setCnpj(String cnpj) {
            this.cnpj = cnpj;
        }
        public String getNome() {
            return nome;
        }
        public void setNome(String nome) {
            this.nome = nome;
        }
        public String getIdentifcadorEtrangeiro() {
            return identifcadorEtrangeiro;
        }
        public void setIdentifcadorEtrangeiro(String identifcadorEtrangeiro) {
            this.identifcadorEtrangeiro = identifcadorEtrangeiro;
        }

        public Boolean getFaturamentoDireto() {
            return faturamentoDireto;
        }
        public void setFaturamentoDireto(Boolean faturamentoDireto) {
            this.faturamentoDireto = faturamentoDireto;
        }

        public String getUsuarioResponsavelId() {
            return usuarioResponsavelId;
        }
        public void setUsuarioResponsavelId(String usuarioResponsavelId) {
            this.usuarioResponsavelId = usuarioResponsavelId;
        }

        public String getDocumentoComprovatorioPath() {
            return documentoComprovatorioPath;
        }
        public void setDocumentoComprovatorioPath(String documentoComprovatorioPath) {
            this.documentoComprovatorioPath = documentoComprovatorioPath;
        }

}
