package com.equipo.crud.excepcion;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * Manejador global de excepciones de los controladores.
 * Muestra el error como mensaje en la pagina de listado en lugar de
 * una pagina de error del servidor.
 *
 * @author Jorge
 */
@ControllerAdvice(annotations = Controller.class)
public class GlobalExceptionHandler {

    /**
     * Maneja la busqueda de un registro inexistente.
     *
     * @param ex excepcion lanzada por el servicio
     * @param ra atributos para pasar el mensaje tras la redireccion
     * @return redireccion al listado
     */
    @ExceptionHandler(RegistroNotFoundException.class)
    public String manejarNoEncontrado(RegistroNotFoundException ex, RedirectAttributes ra) {
        ra.addFlashAttribute("error", ex.getMessage());
        return "redirect:/registros";
    }

    /**
     * Maneja los fallos de la base de datos, por ejemplo si MySQL no esta activo.
     *
     * @param ex excepcion de acceso a datos
     * @param ra atributos para pasar el mensaje tras la redireccion
     * @return redireccion al listado
     */
    @ExceptionHandler(DataAccessException.class)
    public String manejarErrorBaseDatos(DataAccessException ex, RedirectAttributes ra) {
        ra.addFlashAttribute("error", "Ocurrio un error con la base de datos. Intenta de nuevo.");
        return "redirect:/registros";
    }
}
