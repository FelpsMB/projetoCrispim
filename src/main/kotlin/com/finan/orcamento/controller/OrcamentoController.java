package com.finan.orcamento.controller;

import com.finan.orcamento.model.OrcamentoModel;
import com.finan.orcamento.repositories.OrcamentoRepository;
import com.finan.orcamento.service.ClienteService;
import com.finan.orcamento.service.OrcamentoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/orcamentos")
public class OrcamentoController {

    @Autowired
    private OrcamentoService orcamentoService;
    
    @Autowired
    private ClienteService clienteService;

    @Autowired
    private OrcamentoRepository orcamentoRepository;

    @GetMapping("/listar")
    public String listarOrcamentos(Model model){
        model.addAttribute("listaOrcamentos", orcamentoService.buscarCadastro());
        return "orcamento_lista";
    }

    @GetMapping("/delete/{id}")
    public String deleteOrcamento(@PathVariable Long id){
        orcamentoService.deletaOrcamento(id);
        return "redirect:/orcamentos/listar";
    }

    @GetMapping("/cadastro")
    public String formCadastro(Model model){
        model.addAttribute("orcamento", new OrcamentoModel());
        model.addAttribute("listaClientes", clienteService.buscarTodos());
        return "orcamentoPage";
    }

    @PostMapping("/salvar")
    public String cadastraOrcamento(@ModelAttribute OrcamentoModel orcamentoModel){
        orcamentoService.cadastrarOrcamento(orcamentoModel);
        return "redirect:/orcamentos/listar";
    }
    
    @GetMapping("/relatorio")
    public String abrirRelatorio(Model model) {
        model.addAttribute("listaClientes", clienteService.buscarTodos());
        return "relatorioPage";
    }

    @GetMapping("/relatorio/buscar")
    public String buscarRelatorio(
            @RequestParam("inicio") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate inicio,
            @RequestParam("fim") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fim,
            @RequestParam(value = "clienteId", required = false) Long clienteId,
            @RequestParam(value = "valorMin", required = false) BigDecimal valorMin,
            @RequestParam(value = "valorMax", required = false) BigDecimal valorMax,
            Model model) {
        
        List<OrcamentoModel> orcamentos = orcamentoRepository.buscarRelatorioAvancado(inicio, fim, clienteId, valorMin, valorMax);
        
        model.addAttribute("listaOrcamentos", orcamentos);
        model.addAttribute("listaClientes", clienteService.buscarTodos()); 
        return "relatorioPage";
    }
}