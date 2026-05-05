package br.com.miguel.calorias.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
@Entity
@Table(name = "tbl_usuarios")
public class Usuario {

    @Id
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(name = "usuario_id", length = 36, nullable = false, updatable = false)
    private UUID usuarioId;

    @Column(name = "nome", nullable = false, length = 100)
    private String nome;

    @Column(name = "email", nullable = false, length = 100)
    private String email;

    @Column(name = "senha", nullable = false, length = 100)
    private String senha;

    @PrePersist
    public void gerarId() {
        if (usuarioId == null) {
            usuarioId = UUID.randomUUID();
        }
    }
}