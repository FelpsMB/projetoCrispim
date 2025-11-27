package com.finan.orcamento.controller;

import java.time.LocalDate;
import java.util.List;

import com.finan.orcamento.model.ClienteModel;
import com.finan.orcamento.repositories.OrcamentoRepository; 
import com.finan.orcamento.service.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/clientes")
public class ClienteController {

    @Autowired
    private ClienteService clienteService;
    @Autowired
    private OrcamentoRepository orcamentoRepository;

    @GetMapping("/cadastrar")
    public String formCadastro(Model model) {
        model.addAttribute("cliente", new ClienteModel());
        return "cliente_cadastro";
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute ClienteModel cliente) {
        clienteService.salvar(cliente);
        return "redirect:/clientes/listar";
    }

    @GetMapping("/listar")
    public String listar(Model model) {
        model.addAttribute("listaClientes", clienteService.buscarTodos());
        return "cliente_lista";
    }

    @GetMapping("/relatorio-geral")
    public String relatorioGeral(
            @RequestParam(value = "inicio", required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate inicio,
            @RequestParam(value = "fim", required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fim,
            Model model) {

        if (inicio == null) inicio = LocalDate.now().withDayOfMonth(1);
        if (fim == null) fim = LocalDate.now();

        List<com.finan.orcamento.repositories.RelatorioClienteDTO> relatorio = 
                orcamentoRepository.gerarRelatorioClientesPorData(inicio, fim);
        
        model.addAttribute("listaRelatorio", relatorio);
        return "cliente_relatorio_total";
    }

    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable Long id) {
        clienteService.deletar(id);
        return "redirect:/clientes/listar";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        ClienteModel cliente = clienteService.buscarPorId(id);
        model.addAttribute("cliente", cliente);
        return "cliente_cadastro"; 
    }
}