package com.equipo.crud.servicio;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.equipo.crud.modelo.Registro;

/**
 * Contrato de la logica de negocio para los registros.
 * El controlador depende de esta interfaz; la implementacion concreta
 * es {@link RegistroServiceImpl}.
 *
 * @author Jorge
 */
public interface RegistroService {

    /**
     * Lista todos los registros guardados.
     *
     * @return lista de registros; vacia si no hay ninguno
     */
    List<Registro> listar();

    /**
     * Busca un registro por su identificador.
     *
     * @param id identificador del registro
     * @return el registro encontrado
     * @throws com.equipo.crud.excepcion.RegistroNotFoundException si no existe
     */
    Registro buscarPorId(Long id);

    /**
     * Crea un registro nuevo.
     *
     * @param registro datos del nuevo registro (el id se ignora)
     * @return el registro guardado, con su id asignado
     */
    Registro crear(Registro registro);

    /**
     * Actualiza nombre y cantidad de un registro existente.
     *
     * @param id    identificador del registro a modificar
     * @param datos nuevos valores de nombre y cantidad
     * @return el registro actualizado
     * @throws com.equipo.crud.excepcion.RegistroNotFoundException si no existe
     */
    Registro actualizar(Long id, Registro datos);

    /**
     * Elimina un registro.
     *
     * @param id identificador del registro a eliminar
     * @throws com.equipo.crud.excepcion.RegistroNotFoundException si no existe
     */
    void eliminar(Long id);

    /**
     * Elimina varios registros a la vez. Los ids que no existen se ignoran.
     * Si la lista es nula o vacia no hace nada.
     *
     * @param ids identificadores de los registros seleccionados
     * @return cantidad de registros eliminados realmente
     */
    int eliminarVarios(List<Long> ids);

    /**
     * Lista los registros por paginas.
     *
     * @param pageable pagina y tamano solicitados
     * @return pagina de registros
     */
    Page<Registro> listar(Pageable pageable);

    /**
     * Busca registros por nombre y devuelve una pagina de resultados.
     *
     * @param texto    texto a buscar dentro del nombre
     * @param pageable pagina y tamano solicitados
     * @return pagina de registros encontrados
     */
    Page<Registro> buscarPorNombre(String texto, Pageable pageable);
}
