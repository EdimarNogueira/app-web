package com.exemplo.app.usuario;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity                       // esta classe é mapeada para uma tabela
@Table(name = "usuarios")     // nome da tabela no banco
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)  // o banco gera o id
    private Long id;

    @Column(nullable = false, length = 100)
    private String nome;

    @Column(nullable = false, unique = true, length = 150)
    private String email;

    @Column(nullable = false, length = 100)
    private String senha;     // sempre o HASH BCrypt

    @Column(name = "criado_em", nullable = false, updatable = false)
    private LocalDateTime criadoEm;

    protected Usuario() { }   // construtor vazio exigido pelo JPA

    public Usuario(String nome, String email, String senhaHash) {
        this.nome = nome;
        this.email = email;
        this.senha = senhaHash;
    }

    @PrePersist               // executado antes do INSERT (como um "creating" do Eloquent)
    void aoCriar() {
        this.criadoEm = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public String getNome() { return nome; }
    public String getEmail() { return email; }
    public String getSenha() { return senha; }
    public LocalDateTime getCriadoEm() { return criadoEm; }
}
