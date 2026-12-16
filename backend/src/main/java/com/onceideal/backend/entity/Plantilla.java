package com.onceideal.backend.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

// Tabla PLANTILLA del modelo relacional: id_plantilla, nombre_plantilla, fecha_creacion, id_usuario.
// Cambio respecto al modelo de la tercera entrega:
// - formacion: la formación elegida en la pantalla de plantilla (4-3-3, 4-4-2...).
//
// PENDIENTE: la relación con Usuario (id_usuario) y con Tactica (tabla USA)
// se añaden cuando se creen esas entidades.
@Entity
@Table(name = "plantilla")
@Getter
@Setter
@NoArgsConstructor
public class Plantilla {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_plantilla")
    private Long id;

    @Column(name = "nombre_plantilla", nullable = false, length = 80)
    private String nombre;

    @Column(name = "fecha_creacion", nullable = false)
    private LocalDate fechaCreacion;

    @Enumerated(EnumType.STRING)
    @Column(length = 30)
    private Formacion formacion;

    // Relación CONTIENE (N:M): una plantilla tiene muchos jugadores
    // y un jugador puede estar en muchas plantillas.
    // Plantilla es la dueña, así que la relación se cambia desde aquí.
    @ManyToMany
    @JoinTable(
            name = "contiene",
            joinColumns = @JoinColumn(name = "id_plantilla"),
            inverseJoinColumns = @JoinColumn(name = "id_jugador")
    )
    private Set<Jugador> jugadores = new HashSet<>();
}
