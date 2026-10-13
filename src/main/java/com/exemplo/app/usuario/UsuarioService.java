package com.exemplo.app.usuario;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UsuarioService {

    private final UsuarioRepository repository;
    private final PasswordEncoder passwordEncoder;

    // injeção de dependência pelo construtor: o Spring entrega os dois objetos prontos
    public UsuarioService(UsuarioRepository repository, PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional   // tudo aqui dentro roda numa única transação (BEGIN ... COMMIT)
    public Usuario cadastrar(CadastroForm form) {
        String email = form.getEmail().trim().toLowerCase();

        if (repository.existsByEmail(email)) {
            throw new EmailJaCadastradoException(email);
        }

        String hash = passwordEncoder.encode(form.getSenha());
        return repository.save(new Usuario(form.getNome().trim(), email, hash));
    }
}
