package com.exemplo.app.usuario;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.Objects;

@Controller
@RequestMapping("/cadastro")
public class CadastroController {

    private final UsuarioService usuarioService;

    public CadastroController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping                       // GET /cadastro → mostra o formulário
    public String formulario(Model model) {
        model.addAttribute("form", new CadastroForm());
        return "cadastro";            // renderiza templates/cadastro.html
    }

    @PostMapping                      // POST /cadastro → processa o envio
    public String cadastrar(@Valid @ModelAttribute("form") CadastroForm form,
                            BindingResult result) {

        if (!Objects.equals(form.getSenha(), form.getConfirmacaoSenha())) {
            result.rejectValue("confirmacaoSenha", "senha.diferente", "As senhas não conferem");
        }
        if (result.hasErrors()) {
            return "cadastro";        // volta para a tela mostrando os erros
        }

        try {
            usuarioService.cadastrar(form);
        } catch (EmailJaCadastradoException e) {
            result.rejectValue("email", "email.duplicado", "Este e-mail já está cadastrado");
            return "cadastro";
        }

        return "redirect:/login?cadastrado";   // padrão PRG: evita reenviar o form no F5
    }
}
