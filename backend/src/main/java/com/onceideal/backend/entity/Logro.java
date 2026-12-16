package com.onceideal.backend.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

// Tabla LOGRO del modelo relacional: id_logro, nombre_logro, descripcion,
// fecha_obtencion, id_usuario.
// id_usuario y fecha_obtencion pueden ser null: se rellenan cuando un usuario
// consigue el logro (relación CONSIGUE).
@Entity
@Table(name = "logro")
@Getter
@Setter
@NoArgsConstructor
public class Logro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_logro")
    private Long id;

    @Column(name = "nombre_logro", nullable = false, length = 80)
    private String nombre;

    @Column(length = 255)
    private String descripcion;

    @Column(name = "fecha_obtencion")
    private LocalDate fechaObtencion;

    // Relación CONSIGUE (N:1): el usuario que ha conseguido el logro
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario")
    private Usuario usuario;

    // Lado inverso de OTORGA: la relación la lleva Minijuego
    @ManyToMany(mappedBy = "logros")
    private Set<Minijuego> minijuegos = new HashSet<>();
}