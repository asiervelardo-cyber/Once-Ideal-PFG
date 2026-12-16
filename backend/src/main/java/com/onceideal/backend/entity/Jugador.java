package com.onceideal.backend.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

// Tabla JUGADOR del modelo relacional: id_jugador, nombre_jugador, potencial, pais,
// edad, media, valor, id_equipo.
// Cambios respecto al modelo de la tercera entrega:
// - posicion: necesaria para filtrar por posición (historia de usuario 4) y colocar el once.
// - estado_mercado: necesaria para encontrar jugadores libres (historia de usuario 4).
//
// JOINED: JUGADOR_REAL y JUGADOR_CREADO serán tablas propias que comparten id_jugador
// con esta (especialización del modelo entidad-relación).
@Entity
@Table(name = "jugador")
@Inheritance(strategy = InheritanceType.JOINED)
@Getter
@Setter
@NoArgsConstructor
public class Jugador {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_jugador")
    private Long id;

    @Column(name = "nombre_jugador", nullable = false, length = 80)
    private String nombre;

    @Column(nullable = false)
    private int potencial;

    // País o selección del jugador (nacionalidad para los filtros)
    @Column(nullable = false, length = 80)
    private String pais;

    @Column(nullable = false)
    private int edad;

    @Column(nullable = false)
    private int media;

    // Valor de mercado en euros
    @Column(nullable = false)
    private Long valor;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private Posicion posicion;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado_mercado", nullable = false, length = 30)
    private EstadoMercado estadoMercado;

    // Muchos jugadores en un equipo (relación PERTENECE, 0..1).
    // LAZY para que no cargue el equipo si no hace falta, y puede ser null (agente libre).
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_equipo")
    private Equipo equipo;

    // Lado inverso de CONTIENE: la relación la lleva Plantilla
    @ManyToMany(mappedBy = "jugadores")
    private Set<Plantilla> plantillas = new HashSet<>();
}
