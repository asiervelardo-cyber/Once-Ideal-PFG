package com.onceideal.backend.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

// Tabla JUGADOR_REAL del modelo relacional: id_jugador (PK, FK).
// Jugadores de la base de datos del FC 26. Hereda todos los datos de Jugador.
@Entity
@Table(name = "jugador_real")
@PrimaryKeyJoinColumn(name = "id_jugador")
@Getter
@Setter
@NoArgsConstructor
public class JugadorReal extends Jugador {
}