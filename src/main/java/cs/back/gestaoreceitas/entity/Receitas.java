package cs.back.gestaoreceitas.entity;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.List;
import java.time.LocalDateTime;package cs.back.gestaoreceitas.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import org.hibernate.mapping.List;

import java.time.LocalDateTime;

@Entity
@Table(uniqueConstraints = @UniqueConstraint(columnNames = "nome")) // RN01
public class Receitas {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(min = 3, message = "Nome deve ter no mínimo 3 caracteres")
    @Column(unique = true, nullable = false)
    private String nome;

    @NotNull
    @Enumerated(EnumType.STRING)
    private EnumCategoria categoria;

    @NotNull
    @Min(value = 1, message = "Tempo de preparo mínimo é 1 minuto")
    private Integer tempoPreparo;

    @NotNull
    @Min(value = 1, message = "Porções mínimo é 1")
    private Integer porcoes;

    @NotNull
    @Size(min = 1, message = "Informe pelo menos 1 ingrediente")
    @ElementCollection
    @CollectionTable(name = "recipe_ingredientes", joinColumns = @JoinColumn(name = "recipe_id"))
    @Column(name = "ingrediente")
    private List<@NotBlank String> ingredientes;

    @NotBlank
    @Size(min = 10, message = "Modo de preparo deve ter no mínimo 10 caracteres")
    @Column(columnDefinition = "TEXT")
    private String modoPreparo;

    @Column(nullable = false, updatable = false)
    private LocalDateTime dataCadastro;

    @PrePersist
    protected void onCreate() {
        this.dataCadastro = LocalDateTime.now(); // RN02
    }
}
