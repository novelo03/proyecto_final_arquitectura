package com.equipo.crud.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import com.equipo.crud.modelo.Registro;

/**
 * Repositorio de la entidad {@link Registro}.
 * Al extender JpaRepository, Spring crea solo la implementacion y ya incluye
 * las operaciones que usa el servicio:
 * <ul>
 *   <li><code>save(registro)</code>: crea o actualiza un registro</li>
 *   <li><code>findAll()</code>: lista todos los registros</li>
 *   <li><code>findById(id)</code>: busca un registro por su id</li>
 *   <li><code>existsById(id)</code>: comprueba si existe un registro</li>
 *   <li><code>deleteById(id)</code>: elimina un registro</li>
 *   <li><code>deleteAllById(ids)</code>: elimina varios registros</li>
 * </ul>
 *
 * @author Alberto
 */
public interface RegistroRepository extends JpaRepository<Registro, Long> {
}
