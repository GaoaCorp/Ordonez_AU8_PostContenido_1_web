package com.universidad.estudiantes.repository;

import com.universidad.estudiantes.model.Estudiante;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio de la entidad {@link Estudiante}.
 * <p>
 * Al extender {@link JpaRepository} obtenemos "gratis" todos los metodos CRUD
 * estandar:
 * <ul>
 *   <li>{@code findAll()}, {@code findById(id)}</li>
 *   <li>{@code save(entity)}, {@code saveAll(entities)}</li>
 *   <li>{@code deleteById(id)}, {@code deleteAll()}</li>
 *   <li>{@code count()}, {@code existsById(id)}</li>
 * </ul>
 * Ademas, Spring Data JPA genera automaticamente la implementacion SQL
 * de los metodos declarados a continuacion a partir de sus nombres
 * (consultas derivadas).
 *
 * @author Gustavo Adolfo Ordonez Aguilar
 */
@Repository
public interface EstudianteRepository extends JpaRepository<Estudiante, Long> {

    /** Busca estudiantes por carrera (coincidencia exacta, sin distinguir mayusculas). */
    List<Estudiante> findByCarreraIgnoreCase(String carrera);

    /**
     * Busca estudiantes cuyo nombre O apellido contengan el texto indicado
     * (busqueda parcial, LIKE %texto%).
     */
    List<Estudiante> findByNombreContainingOrApellidoContaining(String nombre, String apellido);

    /** Verifica la unicidad del correo antes de guardar (evita el 500 por constraint). */
    Optional<Estudiante> findByCorreoIgnoreCase(String correo);
}
