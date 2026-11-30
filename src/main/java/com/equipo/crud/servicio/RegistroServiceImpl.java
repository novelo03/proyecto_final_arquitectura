package com.equipo.crud.servicio;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.equipo.crud.excepcion.RegistroNotFoundException;
import com.equipo.crud.modelo.Registro;
import com.equipo.crud.repositorio.RegistroRepository;

/**
 * Implementacion de {@link RegistroService} que delega el acceso a datos
 * en {@link RegistroRepository}.
 *
 * @author Jorge
 */
@Service
@Transactional
public class RegistroServiceImpl implements RegistroService {

    /** Repositorio JPA que ejecuta las operaciones sobre la tabla registros. */
    private final RegistroRepository repositorio;

    /**
     * Constructor que recibe el repositorio por inyeccion de dependencias.
     *
     * @param repositorio repositorio de registros
     */
    public RegistroServiceImpl(RegistroRepository repositorio) {
        this.repositorio = repositorio;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional(readOnly = true)
    public List<Registro> listar() {
        return repositorio.findAll();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional(readOnly = true)
    public Registro buscarPorId(Long id) {
        return repositorio.findById(id)
                .orElseThrow(() -> new RegistroNotFoundException(id));
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Registro crear(Registro registro) {
        registro.setId(null); // evita que un id externo sobrescriba otra fila
        return repositorio.save(registro);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Registro actualizar(Long id, Registro datos) {
        Registro existente = buscarPorId(id);
        existente.setNombre(datos.getNombre());
        existente.setCantidad(datos.getCantidad());
        return repositorio.save(existente);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void eliminar(Long id) {
        Registro existente = buscarPorId(id);
        repositorio.delete(existente);
    }

    /**
     * {@inheritDoc}
     * Usa findAllById para no fallar cuando algun id ya no existe.
     */
    @Override
    public int eliminarVarios(List<Long> ids) {
        if (ids == null || ids.isEmpty()) {
            return 0;
        }
        List<Registro> encontrados = repositorio.findAllById(ids);
        repositorio.deleteAll(encontrados);
        return encontrados.size();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional(readOnly = true)
    public Page<Registro> listar(Pageable pageable) {
        return repositorio.findAll(pageable);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional(readOnly = true)
    public Page<Registro> buscarPorNombre(String texto, Pageable pageable) {
        return repositorio.findByNombreContainingIgnoreCase(texto, pageable);
    }
}
