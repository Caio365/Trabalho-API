package com.aula.marmitas.entity.clientes;

// package com.aula.marmitas.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "status")
public class Status {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_status")       // coluna no banco
    private Long idStatus;            // campo em camelCase

    private String ativo;
    private String inativo;
    private String bloqueado;

    public Status() {}

    // ---- GETTERS/SETTERS DA PK (duplos pra compatibilidade) ----
    public Long getIdStatus() { return idStatus; }
    public void setIdStatus(Long idStatus) { this.idStatus = idStatus; }

    // Compatibilidade: muitos controllers/DTOs esperam getId()/setId()
    public Long getId() { return idStatus; }
    public void setId(Long id) { this.idStatus = id; }

    // ---- DEMAIS CAMPOS ----
    public String getAtivo() { return ativo; }
    public void setAtivo(String ativo) { this.ativo = ativo; }
    public String getInativo() { return inativo; }
    public void setInativo(String inativo) { this.inativo = inativo; }
    public String getBloqueado() { return bloqueado; }
    public void setBloqueado(String bloqueado) { this.bloqueado = bloqueado; }
}