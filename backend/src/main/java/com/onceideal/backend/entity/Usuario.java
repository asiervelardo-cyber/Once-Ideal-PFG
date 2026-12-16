package com.onceideal.backend.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

// Tabla USUARIO del modelo relacional: id_usuario, nombre_user, correo, contraseña, rol.
// La columna se llama "contrasena" (sin ñ) para evitar problemas de codificación.
@Entity
@Table(name = "usuario")
@Getter
@Setter
@NoArgsConstructor
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_usuario")
    private Long id;

    @Column(name = "nombre_user", nullable = false, length = 50, unique = true)
    private String nombreUser;

    @Column(nullable = false, length = 120, unique = true)
    private String correo;

    // Se guardará cifrada con BCrypt (60 caracteres), nunca en texto plano
    @Column(name = "contrasena", nullable = false, length = 100)
    private String contrasena;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Rol rol = Rol.USUARIO;

    // Relación CREA (1:N): un usuario crea muchas plantillas
    @OneToMany(mappedBy = "usuario")
    private Set<Plantilla> plantillas = new HashSet<>();

    // Relación PERSONALIZA (1:N): un usuario personaliza muchas tácticas
    @OneToMany(mappedBy = "usuario")
    private Set<Tactica> tacticas = new HashSet<>();

    // Relación JUEGA (N:M): un usuario juega a muchos minijuegos
    // y un minijuego lo juegan muchos usuarios.
    @ManyToMany
    @JoinTable(
            name = "juega",
            joinColumns = @JoinColumn(name = "id_usuario"),
            inverseJoinColumns = @JoinColumn(name = "id_minijuego")
    )
    private Set<Minijuego> minijuegos = new HashSet<>();

    // Relación CONSIGUE (1:N): un usuario consigue muchos logros
    @OneToMany(mappedBy = "usuario")
    private Set<Logro> logros = new HashSet<>();

    // Relación CREA (1:N): un usuario crea muchos jugadores propios
    @OneToMany(mappedBy = "usuario")
    private Set<JugadorCreado> jugadoresCreados = new HashSet<>();
}