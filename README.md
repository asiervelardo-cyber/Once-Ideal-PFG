# Once Ideal ⚽

## Descripción

**Once Ideal** es una web para crear y guardar plantillas del modo Carrera de FC 26. Puedes usar la base de datos de jugadores del juego y añadir tus propios jugadores (creados por ti, de la cantera o generados por el juego).

También incluye:
- un buscador de jugadores para encontrar jóvenes promesas, jugadores libres y su valor de mercado
- tácticas personalizables, incluidos estilos de clubes históricos
- una sección de minijuegos de fútbol, como el wordle de jugadores, el tic-tac-toe o adivinar al jugador por su trayectoria

## Tecnologías utilizadas

| Capa | Tecnología |
|------|------------|
| Front-end | Angular (TypeScript) |
| Back-end | Spring Boot (Java 21), Spring Data JPA, Spring Security |
| Base de datos | MySQL |
| Herramientas | IntelliJ IDEA, Maven, npm, Git y GitHub |

El front-end y el back-end se comunican mediante una API REST con JSON.

## Estructura

```
once-ideal/
├── backend/    # API REST con Spring Boot
├── frontend/   # Aplicación Angular
├── .gitignore
└── README.md
```

## Instrucciones para ejecutarlo

### Requisitos

- JDK 21
- Node.js (LTS) y Angular CLI: `npm install -g @angular/cli`
- MySQL

### 1. Base de datos

Crea la base de datos:

```sql
CREATE DATABASE once_ideal;
```

La contraseña de la base de datos no se sube al repositorio. Defínela como variable de entorno antes de arrancar el back-end:

```bash
# Windows (PowerShell)
$env:DB_PASSWORD="tu_contraseña"

# Mac / Linux
export DB_PASSWORD=tu_contraseña
```

### 2. Back-end

```bash
cd backend
./mvnw spring-boot:run
```

En Windows usa `mvnw spring-boot:run`. La API queda disponible en `http://localhost:8080`.

### 3. Front-end

En otra terminal:

```bash
cd frontend
npm install
ng serve
```

Abre `http://localhost:4200` en el navegador.

## Autor

Asier Velardo Nortes