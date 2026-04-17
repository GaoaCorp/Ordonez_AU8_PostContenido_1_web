package com.universidad.estudiantes.service;

import com.universidad.estudiantes.model.Estudiante;
import com.universidad.estudiantes.repository.EstudianteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Capa de servicio que encapsula la logica de negocio del CRUD de estudiantes.
 * <p>
 * Las operaciones de lectura se anotan con {@code @Transactional(readOnly = true)}
 * para optimizar Hibernate (no marca la sesion como sucia). Las operaciones
 * de escritura usan {@code @Transactional} normal para que la transaccion
 * haga commit al final del metodo (o rollback ante una excepcion).
 *
 * @author Gustavo Adolfo Ordonez Aguilar
 */
@Service
@Transactional(readOnly = true)
public class EstudianteService {

    private final EstudianteRepository repo;

    public EstudianteService(EstudianteRepository repo) {
        this.repo = repo;
    }

    /** Retorna todos los estudiantes almacenados. */
    public List<Estudiante> listarTodos() {
        return repo.findAll();
    }

    /**
     * Busca un estudiante por ID. Si no existe lanza
     * {@link RuntimeException} (capturada aguas arriba por el controlador).
     */
    public Estudiante buscarPorId(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Estudiante no encontrado: " + id));
    }

    /** Busca por correo (usado para validar unicidad antes de guardar). */
    public Optional<Estudiante> buscarPorCorreo(String correo) {
        return repo.findByCorreoIgnoreCase(correo);
    }

    /**
     * Guarda (crea o actualiza) un estudiante. Si no tiene id se inserta,
     * si ya lo tiene se reemplaza el registro existente.
     */
    @Transactional
    public Estudiante guardar(Estudiante estudiante) {
        return repo.save(estudiante);
    }

    /** Elimina un estudiante por ID. */
    @Transactional
    public void eliminar(Long id) {
        repo.deleteById(id);
    }
}
