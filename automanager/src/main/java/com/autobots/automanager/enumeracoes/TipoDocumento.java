package com.autobots.automanager.enumeracoes;

public enum TipoDocumento {
    CPF("CPF"),
    CNPJ("CNPJ"),
    RG("RG"),
    CNH("CNH"),
    PASSAPORTE("Passaporte");

    private final String descricao;

    TipoDocumento(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}