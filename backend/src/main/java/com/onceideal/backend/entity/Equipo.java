package com.onceideal.backend.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

// Tabla EQUIPO del modelo relacional: id_equipo, nombre_equipo, liga, pais.
// Un equipo tiene muchos jugadores (relación PERTENECE).
// Sin CascadeType.REMOVE en jugadores: así es la base de datos la que impide borrar
// un equipo que todavía tiene jugadores (clave foránea jugador.id_equipo).
@Entity
@Table(name = "equipo")
@Getter
@Setter
@NoArgsConstructor
public class Equipo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_equipo")
    private Long id;

    @Column(name = "nombre_equipo", nullable = false, length = 80, unique = true)
    private String nombre;

    @Column(nullable = false, length = 80)
    private String liga;

    @Column(nullable = false, length = 80)
    private String pais;

    // Lado inverso de la relación: la clave foránea está en jugador (id_equipo)
    @OneToMany(mappedBy = "equipo")
    private Set<Jugador> jugadores = new HashSet<>();
}
