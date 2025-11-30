package com.autobots.automanager.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public class VendaDTO {
    private Long id;
    private Long usuarioId;
    private Long mercadoriaId;
    private Integer quantidade;
    private BigDecimal valorTotal;
    private LocalDate dataVenda;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(Long usuarioId) {
        this.usuarioId = usuarioId;
    }

    public Long getMercadoriaId() {
        return mercadoriaId;
    }

    public void setMercadoriaId(Long mercadoriaId) {
        this.mercadoriaId = mercadoriaId;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }

    public BigDecimal getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(BigDecimal valorTotal) {
        this.valorTotal = valorTotal;
    }

    public LocalDate getDataVenda() {
        return dataVenda;
    }

    public void setDataVenda(LocalDate dataVenda) {
        this.dataVenda = dataVenda;
    }
}