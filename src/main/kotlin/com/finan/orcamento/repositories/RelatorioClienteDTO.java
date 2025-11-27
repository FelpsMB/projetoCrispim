package com.finan.orcamento.repositories;

import java.math.BigDecimal;

public interface RelatorioClienteDTO {
    String getNome();
    Long getTotalPedidos();
    BigDecimal getValorTotal();
}