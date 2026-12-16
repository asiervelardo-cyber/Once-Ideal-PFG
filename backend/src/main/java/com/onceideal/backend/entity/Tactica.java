package com.onceideal.backend.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

// Tabla TACTICA del modelo relacional: id_tactica, nombre_tactica, formacion, propiedades, id_usuario.
// id_usuario puede ser null: las tácticas predefinidas (por ejemplo, "Barcelona 2009")
// no pertenecen a ningún usuario; las personalizadas sí (relación PERSONALIZA).
@Entity
@Table(name = "tactica")
@Getter
@Setter
@NoArgsConstructor
public class Tactica {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_tactica")
    private Long id;

    @Column(name = "nombre_tactica", nullable = false, length = 80)
    private String nombre;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private Formacion formacion;

    // Opciones tácticas (presión, amplitud, estilo de ataque...) guardadas como texto
    @Column(columnDefinition = "TEXT")
    private String propiedades;

    // Relación PERSONALIZA (N:1): una táctica personalizada pertenece a un usuario
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario")
    private Usuario usuario;

    // Lado inverso de USA: la relación la lleva Plantilla
    @ManyToMany(mappedBy = "tacticas")
    private Set<Plantilla> plantillas = new HashSet<>();
}