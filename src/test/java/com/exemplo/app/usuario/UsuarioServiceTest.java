package com.exemplo.app.usuario;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UsuarioServiceTest {

    @Mock UsuarioRepository repository;        // "dublê": não acessa banco
    @Mock PasswordEncoder passwordEncoder;     // "dublê": não calcula BCrypt
    @InjectMocks UsuarioService service;       // o objeto real, recebendo os dublês

    private CadastroForm form(String nome, String email, String senha) {
        CadastroForm f = new CadastroForm();
        f.setNome(nome);
        f.setEmail(email);
        f.setSenha(senha);
        f.setConfirmacaoSenha(senha);
        return f;
    }

    @Test
    void cadastrarNormalizaEmailEGravaHash() {
        when(repository.existsByEmail("ana@teste.com")).thenReturn(false);
        when(passwordEncoder.encode("senha12345")).thenReturn("HASH");
        when(repository.save(any(Usuario.class))).thenAnswer(inv -> inv.getArgument(0));

        Usuario usuario = service.cadastrar(form("  Ana  ", "  Ana@Teste.COM ", "senha12345"));

        assertThat(usuario.getNome()).isEqualTo("Ana");
        assertThat(usuario.getEmail()).isEqualTo("ana@teste.com");
        assertThat(usuario.getSenha()).isEqualTo("HASH");
    }

    @Test
    void emailJaCadastradoLancaExcecaoENaoGrava() {
        when(repository.existsByEmail("ana@teste.com")).thenReturn(true);

        assertThatThrownBy(() -> service.cadastrar(form("Ana", "ana@teste.com", "senha12345")))
                .isInstanceOf(EmailJaCadastradoException.class);

        verify(repository, never()).save(any());
        verify(passwordEncoder, never()).encode(any());
    }
}
