package com.equipo.crud.controlador;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.equipo.crud.modelo.Registro;
import com.equipo.crud.servicio.RegistroService;

import jakarta.validation.Valid;

/**
 * Controlador MVC de los registros. Recibe las peticiones del navegador,
 * llama al servicio y devuelve la vista o redirige.
 * Las acciones que modifican datos usan POST, y tras cada una se redirige
 * al listado (patron Post/Redirect/Get).
 *
 * @author Jorge
 */
@Controller
@RequestMapping("/registros")
public class RegistroController {

    /** Numero de registros que se muestran por pagina en el listado. */
    private static final int TAMANO_PAGINA = 10;

    /** Servicio con la logica de negocio de los registros. */
    private final RegistroService servicio;

    /**
     * Constructor que recibe el servicio por inyeccion de dependencias.
     *
     * @param servicio servicio de registros
     */
    public RegistroController(RegistroService servicio) {
        this.servicio = servicio;
    }

    /**
     * Muestra la tabla de registros por paginas. Si se envia un texto en "q",
     * muestra solo los registros cuyo nombre lo contenga.
     *
     * @param pagina numero de pagina (empieza en 0)
     * @param busqueda texto a buscar en el nombre; puede estar vacio
     * @param modelo modelo de la vista
     * @return nombre de la vista "listar"
     */
    @GetMapping
    public String listar(@RequestParam(value = "page", defaultValue = "0") int pagina,
                         @RequestParam(value = "q", required = false, defaultValue = "") String busqueda,
                         Model modelo) {
        Pageable pageable = PageRequest.of(Math.max(pagina, 0), TAMANO_PAGINA, Sort.by("id"));
        Page<Registro> resultado = busqueda.isBlank()
                ? servicio.listar(pageable)
                : servicio.buscarPorNombre(busqueda.trim(), pageable);
        modelo.addAttribute("registros", resultado.getContent());
        modelo.addAttribute("pagina", resultado);
        modelo.addAttribute("q", busqueda);
        return "listar";
    }

    /**
     * Muestra el formulario vacio para crear un registro.
     *
     * @param modelo modelo de la vista
     * @return nombre de la vista "formulario"
     */
    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model modelo) {
        modelo.addAttribute("registro", new Registro());
        modelo.addAttribute("modo", "crear");
        return "formulario";
    }

    /**
     * Guarda un registro nuevo si los datos son validos.
     *
     * @param registro datos enviados por el formulario
     * @param errores  resultado de la validacion
     * @param ra       atributos para el mensaje tras la redireccion
     * @param modelo   modelo para volver al formulario si hay errores
     * @return a la vista "formulario" si hay errores; si no, redirige al listado
     */
    @PostMapping
    public String crear(@Valid @ModelAttribute("registro") Registro registro,
                        BindingResult errores,
                        RedirectAttributes ra,
                        Model modelo) {
        if (errores.hasErrors()) {
            modelo.addAttribute("modo", "crear");
            return "formulario";
        }
        servicio.crear(registro);
        ra.addFlashAttribute("mensaje", "Registro creado correctamente");
        return "redirect:/registros";
    }

    /**
     * Muestra el formulario con los datos de un registro para editarlo.
     *
     * @param id     identificador del registro
     * @param modelo modelo de la vista
     * @return nombre de la vista "formulario"
     */
    @GetMapping("/{id}/editar")
    public String mostrarFormularioEditar(@PathVariable Long id, Model modelo) {
        modelo.addAttribute("registro", servicio.buscarPorId(id));
        modelo.addAttribute("modo", "editar");
        return "formulario";
    }

    /**
     * Actualiza un registro existente si los datos son validos.
     *
     * @param id       identificador del registro a modificar
     * @param registro nuevos datos enviados por el formulario
     * @param errores  resultado de la validacion
     * @param ra       atributos para el mensaje tras la redireccion
     * @param modelo   modelo para volver al formulario si hay errores
     * @return a la vista "formulario" si hay errores; si no, redirige al listado
     */
    @PostMapping("/{id}")
    public String actualizar(@PathVariable Long id,
                             @Valid @ModelAttribute("registro") Registro registro,
                             BindingResult errores,
                             RedirectAttributes ra,
                             Model modelo) {
        if (errores.hasErrors()) {
            modelo.addAttribute("modo", "editar");
            return "formulario";
        }
        servicio.actualizar(id, registro);
        ra.addFlashAttribute("mensaje", "Registro actualizado correctamente");
        return "redirect:/registros";
    }

    /**
     * Elimina un solo registro.
     *
     * @param id identificador del registro a eliminar
     * @param ra atributos para el mensaje tras la redireccion
     * @return redireccion al listado
     */
    @PostMapping("/{id}/eliminar")
    public String eliminar(@PathVariable Long id, RedirectAttributes ra) {
        servicio.eliminar(id);
        ra.addFlashAttribute("mensaje", "Registro eliminado correctamente");
        return "redirect:/registros";
    }

    /**
     * Elimina los registros marcados con la casilla de verificacion.
     * El formulario de la tabla envia los ids en el parametro "ids".
     *
     * @param ids identificadores seleccionados; puede ser nulo si no se marco ninguno
     * @param ra  atributos para el mensaje tras la redireccion
     * @return redireccion al listado
     */
    @PostMapping("/eliminar-seleccionados")
    public String eliminarSeleccionados(@RequestParam(value = "ids", required = false) List<Long> ids,
                                        RedirectAttributes ra) {
        if (ids == null || ids.isEmpty()) {
            ra.addFlashAttribute("error", "No seleccionaste ningun registro");
            return "redirect:/registros";
        }
        int eliminados = servicio.eliminarVarios(ids);
        ra.addFlashAttribute("mensaje", eliminados + " registro(s) eliminado(s)");
        return "redirect:/registros";
    }
}
