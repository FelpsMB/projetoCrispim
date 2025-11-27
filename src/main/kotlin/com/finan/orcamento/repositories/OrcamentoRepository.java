package com.finan.orcamento.repositories;

import com.finan.orcamento.model.OrcamentoModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface OrcamentoRepository extends JpaRepository<OrcamentoModel, Long> {

    @Query("SELECT o FROM OrcamentoModel o WHERE " +
           "o.data BETWEEN :inicio AND :fim " +
           "AND (:clienteId IS NULL OR o.cliente.id = :clienteId) " +
           "AND (:min IS NULL OR o.valorOrcamento >= :min) " +
           "AND (:max IS NULL OR o.valorOrcamento <= :max)")
    List<OrcamentoModel> buscarRelatorioAvancado(
            @Param("inicio") LocalDate inicio, 
            @Param("fim") LocalDate fim, 
            @Param("clienteId") Long clienteId, 
            @Param("min") BigDecimal min, 
            @Param("max") BigDecimal max);

    @Query("SELECT o.cliente.nome AS nome, COUNT(o) AS totalPedidos, SUM(o.valorOrcamento) AS valorTotal " +
           "FROM OrcamentoModel o " +
           "WHERE o.data BETWEEN :inicio AND :fim " +
           "GROUP BY o.cliente.nome")
    List<RelatorioClienteDTO> gerarRelatorioClientesPorData(
            @Param("inicio") LocalDate inicio, 
            @Param("fim") LocalDate fim);
}