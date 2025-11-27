package com.finan.orcamento.controller;

import com.finan.orcamento.model.UsuarioModel;
import com.finan.orcamento.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping("/login")
    public String telaLogin() {
        return "login"; 
    }

    @PostMapping("/logar")
    public String logar(UsuarioModel usuario, Model model) {
        UsuarioModel usuarioBanco = usuarioService.buscarPorCpf(usuario.getCpf());

        if (usuarioBanco != null && usuarioBanco.getSenha().equals(usuario.getSenha())) {
            return "redirect:/";
        }
        
        model.addAttribute("erro", "CPF ou senha inválidos");
        return "login"; 
    }

    @GetMapping("/usuario/cadastrar")
    public String formCadastro(Model model) {
        model.addAttribute("usuario", new UsuarioModel());
        return "usuarioPage";
    }

    @PostMapping("/usuario/salvar")
    public String salvar(UsuarioModel usuario) {
        usuarioService.salvar(usuario);
        return "redirect:/login"; 
}
}