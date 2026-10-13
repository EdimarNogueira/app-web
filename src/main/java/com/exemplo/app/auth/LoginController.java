package com.exemplo.app.auth;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginController {

    @GetMapping("/login")
    public String login() {
        return "login";   // só mostra a tela; o POST /login é processado pelo Spring Security
    }
}
