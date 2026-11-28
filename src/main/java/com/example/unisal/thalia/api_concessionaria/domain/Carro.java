package com.example.unisal.thalia.api_concessionaria.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

// Indica que a classe será mapeada como uma tabela no banco de dados
@Entity
public class Carro {

    // Define o ID como chave primária e gera seu valor automaticamente
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Atributos que armazenam as informações do veículo
    private String marca;
    private String modelo;
    private Integer anoFabricacao;
    private Integer anoModelo;
    private String motorizacao;

    // Retorna o ID do veículo
    public Long getId() {
        return id;
    }

    // Define o ID do veículo
    public void setId(Long id) {
        this.id = id;
    }

    // Retorna a marca do veículo
    public String getMarca() {
        return marca;
    }

    // Define a marca do veículo
    public void setMarca(String marca) {
        this.marca = marca;
    }

    // Retorna o modelo do veículo
    public String getModelo() {
        return modelo;
    }

    // Define o modelo do veículo
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    // Retorna o ano de fabricação
    public Integer getAnoFabricacao() {
        return anoFabricacao;
    }

    // Define o ano de fabricação
    public void setAnoFabricacao(Integer anoFabricacao) {
        this.anoFabricacao = anoFabricacao;
    }

    // Retorna o ano do modelo
    public Integer getAnoModelo() {
        return anoModelo;
    }

    // Define o ano do modelo
    public void setAnoModelo(Integer anoModelo) {
        this.anoModelo = anoModelo;
    }

    // Retorna a motorização do veículo
    public String getMotorizacao() {
        return motorizacao;
    }

    // Define a motorização do veículo
    public void setMotorizacao(String motorizacao) {
        this.motorizacao = motorizacao;
    }
}