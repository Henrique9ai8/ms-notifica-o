package com.sarf.ms_notificacao.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "denuncias")
public class Denuncia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "CPF da vítima é obrigatório")
    @Pattern(regexp = "\\d{11}", message = "CPF deve ter 11 dígitos")
    @Column(nullable = false, length = 11)
    private String cpfVitima;

    @NotBlank(message = "Chave Pix do golpista é obrigatória")
    @Column(nullable = false)
    private String chavePixGolpista;

    @NotNull(message = "Valor transferido é obrigatório")
    @Positive(message = "Valor deve ser positivo")
    @Column(nullable = false)
    private Double valorTransferido;

    @NotNull(message = "Data da transação é obrigatória")
    @Column(nullable = false)
    private LocalDateTime dataTransacao;

    @Column(nullable = false)
    private LocalDateTime dataDenuncia;

    @Column(length = 1000)
    private String descricao;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private StatusDenuncia status;

    // Método executado antes de salvar
    @PrePersist
    public void prePersist() {
        this.dataDenuncia = LocalDateTime.now();
        this.status = StatusDenuncia.PENDENTE;
    }

    public Denuncia() {
    }

    public Denuncia(String cpfVitima, String chavePixGolpista, Double valorTransferido, 
                    LocalDateTime dataTransacao, String descricao) {
        this.cpfVitima = cpfVitima;
        this.chavePixGolpista = chavePixGolpista;
        this.valorTransferido = valorTransferido;
        this.dataTransacao = dataTransacao;
        this.descricao = descricao;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCpfVitima() {
        return cpfVitima;
    }

    public void setCpfVitima(String cpfVitima) {
        this.cpfVitima = cpfVitima;
    }

    public String getChavePixGolpista() {
        return chavePixGolpista;
    }

    public void setChavePixGolpista(String chavePixGolpista) {
        this.chavePixGolpista = chavePixGolpista;
    }

    public Double getValorTransferido() {
        return valorTransferido;
    }

    public void setValorTransferido(Double valorTransferido) {
        this.valorTransferido = valorTransferido;
    }

    public LocalDateTime getDataTransacao() {
        return dataTransacao;
    }

    public void setDataTransacao(LocalDateTime dataTransacao) {
        this.dataTransacao = dataTransacao;
    }

    public LocalDateTime getDataDenuncia() {
        return dataDenuncia;
    }

    public void setDataDenuncia(LocalDateTime dataDenuncia) {
        this.dataDenuncia = dataDenuncia;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public StatusDenuncia getStatus() {
        return status;
    }

    public void setStatus(StatusDenuncia status) {
        this.status = status;
    }
}