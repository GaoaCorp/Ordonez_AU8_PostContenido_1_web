# Estudiantes — CRUD con Spring Boot, JPA, Hibernate y MySQL

**Autor:** Gustavo Adolfo Ordoñez Aguilar  
**Asignatura:** Programación Web — Unidad 8: Persistencia con JPA/Hibernate (Post-Contenido 1)  
**Institución:** Universidad de Santander (UDES) — Ingeniería de Sistemas  
**Año:** 2026

---

## 📋 Descripción

Aplicación web CRUD completa para gestionar **Estudiantes**, construida con **Spring Boot 3**, **Spring Data JPA**, **Hibernate** como proveedor ORM y **MySQL 8** como motor de base de datos. Incluye:

- Entidad JPA con anotaciones de persistencia (`@Entity`, `@Table`, `@Id`, `@GeneratedValue`, `@Column`).
- Validación de datos con Bean Validation (`@NotBlank`, `@Size`, `@Email`).
- Repositorio Spring Data JPA con consultas derivadas.
- Servicio transaccional (`@Service`, `@Transactional`).
- Controlador MVC con `@Valid` + `BindingResult` para mostrar errores sin perder los datos del formulario.
- Plantillas Thymeleaf con estilos modernos.
- Patrón Post/Redirect/Get en operaciones de escritura.
- Control explícito de unicidad del correo con mensaje de error amigable.

## 🛠 Tecnologías

| Tecnología | Versión |
|---|---|
| Java | 17 |
| Spring Boot | 3.2.5 |
| Spring Web | incluido |
| Spring Data JPA | incluido |
| Hibernate (ORM) | incluido con JPA |
| Thymeleaf | incluido |
| Bean Validation | incluido |
| MySQL Connector/J | incluido |
| H2 (perfil `dev` opcional) | incluido |
| Maven | 3.8+ |

## 📁 Estructura del proyecto

```
estudiantes/
├── pom.xml
├── README.md
├── .gitignore
├── db/
│   └── init.sql                                  ← script para crear BD y usuario
├── docs/capturas/                                ← screenshots de cada operación
└── src/
    ├── main/
    │   ├── java/com/universidad/estudiantes/
    │   │   ├── EstudiantesApplication.java
    │   │   ├── model/
    │   │   │   └── Estudiante.java              ← entidad JPA con validaciones
    │   │   ├── repository/
    │   │   │   └── EstudianteRepository.java    ← extiende JpaRepository
    │   │   ├── service/
    │   │   │   └── EstudianteService.java       ← lógica de negocio + @Transactional
    │   │   └── controller/
    │   │       ├── EstudianteController.java    ← rutas CRUD + @Valid
    │   │       └── HomeController.java          ← redirige "/" a "/estudiantes"
    │   └── resources/
    │       ├── application.properties           ← config MySQL por defecto
    │       ├── application-dev.properties       ← perfil H2 opcional
    │       └── templates/estudiantes/
    │           ├── lista.html
    │           ├── formulario.html
    │           └── confirmar-eliminar.html
    └── test/java/com/universidad/estudiantes/
        └── EstudiantesApplicationTests.java
```

## 🚀 Cómo ejecutar

### Prerrequisitos
- JDK **17** o superior en el `PATH`.
- Maven 3.8+.
- MySQL 8.x en ejecución.

### Opción A — Con MySQL (requerido por la guía)

**1. Crear la base de datos y el usuario:**

```bash
mysql -u root -p < db/init.sql
```

O manualmente en la consola de MySQL:

```sql
CREATE DATABASE estudiantes_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
CREATE USER 'appuser'@'localhost' IDENTIFIED BY 'apppass';
GRANT ALL PRIVILEGES ON estudiantes_db.* TO 'appuser'@'localhost';
FLUSH PRIVILEGES;
```

**Alternativa con Docker** (ahorra instalar MySQL localmente):

```bash
docker run -d --name mysql-estudiantes \
  -p 3306:3306 \
  -e MYSQL_ROOT_PASSWORD=root \
  -e MYSQL_DATABASE=estudiantes_db \
  -e MYSQL_USER=appuser \
  -e MYSQL_PASSWORD=apppass \
  mysql:8
```

**2. Ejecutar la aplicación:**

```bash
mvn spring-boot:run
```

Hibernate creará automáticamente la tabla `estudiantes` (por la propiedad `spring.jpa.hibernate.ddl-auto=update`).

**3. Abrir en el navegador:**

```
http://localhost:8080/estudiantes
```

### Opción B — Sin MySQL (perfil `dev` con H2 en memoria)

Si solo quieres probar rápidamente sin instalar MySQL:

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

Los datos se guardan en memoria y se pierden al reiniciar. La consola H2 queda disponible en `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:estudiantes_db`, usuario `sa`, sin contraseña).

## 🧩 Qué hace cada componente

- **`Estudiante`** — entidad JPA. `@Entity` la marca como persistente. `@GeneratedValue(IDENTITY)` delega a MySQL la generación del ID (`AUTO_INCREMENT`). Las anotaciones de validación se disparan cuando el controlador recibe un `@Valid` en el body.
- **`EstudianteRepository`** — interfaz que extiende `JpaRepository<Estudiante, Long>`. Spring Data JPA genera en tiempo de arranque una implementación dinámica con todos los métodos CRUD + las consultas derivadas (`findByCarreraIgnoreCase`, `findByCorreoIgnoreCase`, etc.).
- **`EstudianteService`** — `@Service` singleton. Marca los métodos con `@Transactional(readOnly = true)` para lecturas y `@Transactional` para escrituras, garantizando consistencia.
- **`EstudianteController`** — `@Controller` MVC bajo `/estudiantes`. Cada POST retorna `redirect:/estudiantes` (patrón PRG). Si `BindingResult.hasErrors()`, re-renderiza el formulario conservando los datos y mostrando los errores en cada campo.

## 🔄 Flujo CRUD y rutas

| Método | Ruta | Acción |
|---|---|---|
| GET | `/estudiantes` | Listar todos los estudiantes |
| GET | `/estudiantes/nuevo` | Formulario vacío para crear |
| GET | `/estudiantes/editar/{id}` | Formulario pre-rellenado |
| POST | `/estudiantes/guardar` | Valida y persiste (crea o actualiza) |
| GET | `/estudiantes/eliminar/{id}` | Pantalla de confirmación |
| POST | `/estudiantes/eliminar/{id}` | Borra y redirige |

## 🗄 Esquema de la tabla generada

```sql
CREATE TABLE estudiantes (
    id        BIGINT       NOT NULL AUTO_INCREMENT,
    nombre    VARCHAR(100) NOT NULL,
    apellido  VARCHAR(100) NOT NULL,
    correo    VARCHAR(150) NOT NULL UNIQUE,
    carrera   VARCHAR(100) NOT NULL,
    PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
```

Para verificar en MySQL después de arrancar:

```sql
USE estudiantes_db;
SHOW TABLES;
DESCRIBE estudiantes;
SELECT * FROM estudiantes;
```

## 📸 Capturas de pantalla

### Consola: Hibernate creando la tabla
![Arranque Hibernate](docs/capturas/01-consola-hibernate.png)

### Lista de estudiantes (con 3 registros)
![Lista](docs/capturas/02-lista-estudiantes.png)

### Formulario de creación
![Formulario nuevo](docs/capturas/03-formulario-nuevo.png)

### Validación: error de correo duplicado
![Validación](docs/capturas/04-validacion-error.png)

### Confirmación de eliminación
![Confirmar eliminar](docs/capturas/05-confirmar-eliminar.png)

### Verificación en MySQL (SELECT * FROM estudiantes)
![MySQL verificación](docs/capturas/06-mysql-select.png)

## ✅ Checklist de verificación

- [x] La aplicación arranca y la consola muestra `Hibernate: create table estudiantes (...)` y `Started EstudiantesApplication`.
- [x] En MySQL `SHOW TABLES` muestra la tabla `estudiantes`.
- [x] Al crear estudiantes desde `/estudiantes/nuevo`, los registros aparecen en la lista y en `SELECT * FROM estudiantes`.
- [x] Al editar un estudiante, los cambios se reflejan en la lista y en la BD.
- [x] Al eliminar un estudiante, desaparece de la lista y de la tabla.
- [x] Intentar crear un estudiante con un correo ya registrado muestra el mensaje de error de validación sin perder los datos ingresados en el formulario.

## 📄 Licencia

Proyecto académico — Universidad de Santander, 2026.
