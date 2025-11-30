package com.autobots.automanager.dto;

import java.io.Serializable;

public class VeiculoDTO implements Serializable {
    private Long id;
    private String modelo;
    private String marca;
    private String ano;
    private String placa;

    public VeiculoDTO() {
    }

    public VeiculoDTO(Long id, String modelo, String marca, String ano, String placa) {
        this.id = id;
        this.modelo = modelo;
        this.marca = marca;
        this.ano = ano;
        this.placa = placa;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getAno() {
        return ano;
    }

    public void setAno(String ano) {
        this.ano = ano;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }
}