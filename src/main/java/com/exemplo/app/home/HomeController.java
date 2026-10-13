package com.exemplo.app.home;

import com.exemplo.app.usuario.UsuarioRepository;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final UsuarioRepository repository;

    public HomeController(UsuarioRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/")
    public String home(Authentication authentication, Model model) {
        return repository.findByEmail(authentication.getName())
                .map(usuario -> {                       // achou: mostra a home
                    model.addAttribute("usuario", usuario);
                    return "home";
                })
                .orElse("redirect:/login?error");       // não achou: volta ao login
    }
}
