package com.onceideal.backend.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

// Tabla JUGADOR_CREADO del modelo relacional: id_jugador (PK, FK), id_usuario (FK).
// Jugadores añadidos por un usuario (creados, de la cantera o generados por el juego).
@Entity
@Table(name = "jugador_creado")
@PrimaryKeyJoinColumn(name = "id_jugador")
@Getter
@Setter
@NoArgsConstructor
public class JugadorCreado extends Jugador {

    // Relación CREA (N:1): el usuario que ha creado el jugador
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_usuario", nullable = false)
    private Usuario usuario;
}