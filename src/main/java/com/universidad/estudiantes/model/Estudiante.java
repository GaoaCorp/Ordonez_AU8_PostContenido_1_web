package com.universidad.estudiantes.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Entidad JPA que representa un Estudiante.
 * <p>
 * Anotaciones de persistencia:
 * <ul>
 *   <li>{@code @Entity}  - indica a JPA que esta clase se mapea a una tabla.</li>
 *   <li>{@code @Table}   - configura el nombre exacto de la tabla.</li>
 *   <li>{@code @Id} + {@code @GeneratedValue(IDENTITY)}  - el ID se
 *       genera automaticamente por la base de datos (AUTO_INCREMENT en MySQL).</li>
 *   <li>{@code @Column}  - controla nombre, nulabilidad, unicidad y longitud
 *       de cada columna.</li>
 * </ul>
 * Anotaciones de validacion (Bean Validation / Jakarta Validation):
 * <ul>
 *   <li>{@code @NotBlank} - el campo no puede ser null ni cadena vacia/espacios.</li>
 *   <li>{@code @Size}     - valida longitud minima y maxima.</li>
 *   <li>{@code @Email}    - valida el formato de una direccion de correo.</li>
 * </ul>
 *
 * @author Gustavo Adolfo Ordonez Aguilar
 */
@Entity
@Table(name = "estudiantes")
public class Estudiante {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(min = 2, max = 100, message = "El nombre debe tener entre 2 y 100 caracteres")
    @Column(name = "nombre", nullable = false, length = 100)
    private String nombre;

    @NotBlank(message = "El apellido es obligatorio")
    @Size(min = 2, max = 100, message = "El apellido debe tener entre 2 y 100 caracteres")
    @Column(name = "apellido", nullable = false, length = 100)
    private String apellido;

    @NotBlank(message = "El correo es obligatorio")
    @Email(message = "El correo debe ser una direccion valida")
    @Column(name = "correo", nullable = false, unique = true, length = 150)
    private String correo;

    @NotBlank(message = "La carrera es obligatoria")
    @Size(min = 2, max = 100, message = "La carrera debe tener entre 2 y 100 caracteres")
    @Column(name = "carrera", nullable = false, length = 100)
    private String carrera;

    /** Constructor vacio requerido por JPA. */
    public Estudiante() {
    }

    /** Constructor de conveniencia (util para tests y datos iniciales). */
    public Estudiante(String nombre, String apellido, String correo, String carrera) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.correo = correo;
        this.carrera = carrera;
    }

    // ================= Getters y Setters =================

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getCarrera() {
        return carrera;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }

    @Override
    public String toString() {
        return "Estudiante{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", apellido='" + apellido + '\'' +
                ", correo='" + correo + '\'' +
                ", carrera='" + carrera + '\'' +
                '}';
    }
}
