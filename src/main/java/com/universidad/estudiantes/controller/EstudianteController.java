package com.universidad.estudiantes.controller;

import com.universidad.estudiantes.model.Estudiante;
import com.universidad.estudiantes.service.EstudianteService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;

/**
 * Controlador MVC del CRUD de estudiantes.
 * <p>
 * Todas las rutas cuelgan de {@code /estudiantes}. Las operaciones de
 * escritura aplican el patron Post/Redirect/Get (retornan
 * {@code redirect:/estudiantes}) para evitar el reenvio de formulario
 * al pulsar F5 en el navegador.
 * <p>
 * La validacion se dispara con {@code @Valid}: si falla, {@link BindingResult}
 * contiene los errores y se re-renderiza el formulario sin perder los datos
 * que el usuario ya habia ingresado.
 *
 * @author Gustavo Adolfo Ordonez Aguilar
 */
@Controller
@RequestMapping("/estudiantes")
public class EstudianteController {

    private final EstudianteService service;

    public EstudianteController(EstudianteService service) {
        this.service = service;
    }

    /** GET /estudiantes -> lista todos los estudiantes. */
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("estudiantes", service.listarTodos());
        return "estudiantes/lista";
    }

    /** GET /estudiantes/nuevo -> formulario vacio para crear. */
    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("estudiante", new Estudiante());
        model.addAttribute("titulo", "Nuevo Estudiante");
        return "estudiantes/formulario";
    }

    /** GET /estudiantes/editar/{id} -> formulario pre-rellenado. */
    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model model) {
        model.addAttribute("estudiante", service.buscarPorId(id));
        model.addAttribute("titulo", "Editar Estudiante");
        return "estudiantes/formulario";
    }

    /**
     * POST /estudiantes/guardar -> valida y persiste (crea o actualiza).
     * Si hay errores de validacion, re-renderiza el formulario conservando
     * los datos y mostrando los mensajes de error.
     */
    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute Estudiante estudiante,
                          BindingResult result,
                          Model model,
                          RedirectAttributes flash) {

        // Validamos la unicidad del correo de forma explicita para mostrar
        // un mensaje amigable en lugar del stacktrace de la constraint.
        Optional<Estudiante> conMismoCorreo = service.buscarPorCorreo(estudiante.getCorreo());
        if (conMismoCorreo.isPresent()
                && !conMismoCorreo.get().getId().equals(estudiante.getId())) {
            result.rejectValue("correo", "duplicado",
                    "Ya existe un estudiante registrado con ese correo");
        }

        if (result.hasErrors()) {
            model.addAttribute("titulo", estudiante.getId() == null
                    ? "Nuevo Estudiante"
                    : "Editar Estudiante");
            return "estudiantes/formulario";
        }

        service.guardar(estudiante);
        flash.addFlashAttribute("mensaje",
                estudiante.getId() == null
                        ? "Estudiante creado correctamente"
                        : "Estudiante actualizado correctamente");
        return "redirect:/estudiantes";
    }

    /** GET /estudiantes/eliminar/{id} -> pagina de confirmacion. */
    @GetMapping("/eliminar/{id}")
    public String confirmarEliminar(@PathVariable Long id, Model model) {
        model.addAttribute("estudiante", service.buscarPorId(id));
        return "estudiantes/confirmar-eliminar";
    }

    /** POST /estudiantes/eliminar/{id} -> elimina y redirige. */
    @PostMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id, RedirectAttributes flash) {
        service.eliminar(id);
        flash.addFlashAttribute("mensaje", "Estudiante eliminado correctamente");
        return "redirect:/estudiantes";
    }
}
