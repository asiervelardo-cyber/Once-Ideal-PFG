package com.onceideal.backend.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

// Tabla MINIJUEGO del modelo relacional: id_minijuego, nombre_juego, reglas.
@Entity
@Table(name = "minijuego")
@Getter
@Setter
@NoArgsConstructor
public class Minijuego {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_minijuego")
    private Long id;

    @Column(name = "nombre_juego", nullable = false, length = 80, unique = true)
    private String nombre;

    @Column(columnDefinition = "TEXT")
    private String reglas;

    // Lado inverso de JUEGA: la relación la lleva Usuario
    @ManyToMany(mappedBy = "minijuegos")
    private Set<Usuario> usuarios = new HashSet<>();

    // Relación OTORGA (N:M): un minijuego otorga varios logros
    // y un logro puede conseguirse en varios minijuegos.
    @ManyToMany
    @JoinTable(
            name = "otorga",
            joinColumns = @JoinColumn(name = "id_minijuego"),
            inverseJoinColumns = @JoinColumn(name = "id_logro")
    )
    private Set<Logro> logros = new HashSet<>();
}