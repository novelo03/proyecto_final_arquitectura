package com.equipo.crud.excepcion;

/**
 * Se lanza cuando se pide un registro que no existe en la base de datos.
 * El {@link GlobalExceptionHandler} la convierte en un mensaje para el usuario.
 *
 * @author Jorge
 */
public class RegistroNotFoundException extends RuntimeException {

    /** Version de serializacion de la clase. */
    private static final long serialVersionUID = 1L;

    /**
     * Crea la excepcion indicando el id que no se encontro.
     *
     * @param id identificador del registro buscado
     */
    public RegistroNotFoundException(Long id) {
        super("No existe un registro con id " + id);
    }
}
