package com.equipo.crud.modelo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * Entidad que representa un registro de la tabla <code>registros</code>.
 * Cada objeto de esta clase corresponde a una fila de la base de datos.
 * Tambien declara las reglas de validacion de sus datos.
 *
 * @author Alberto
 */
@Entity
@Table(name = "registros")
public class Registro {

    /** Identificador unico. Lo genera MySQL (AUTO_INCREMENT) al insertar. */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Texto del registro. Obligatorio y de maximo 100 caracteres. */
    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 100, message = "El nombre no puede tener mas de 100 caracteres")
    @Column(nullable = false, length = 100)
    private String nombre;

    /** Valor numerico del registro. Obligatorio y no negativo. */
    @NotNull(message = "La cantidad es obligatoria")
    @Min(value = 0, message = "La cantidad no puede ser negativa")
    @Column(nullable = false)
    private Integer cantidad = 0;

    /**
     * Constructor vacio. JPA lo necesita para crear objetos al leer filas
     * y Spring lo usa para llenar el formulario.
     */
    public Registro() {
    }

    /**
     * Crea un registro nuevo. El id queda en null hasta que se guarde.
     *
     * @param nombre   texto del registro
     * @param cantidad valor numerico del registro
     */
    public Registro(String nombre, Integer cantidad) {
        this.nombre = nombre;
        this.cantidad = cantidad;
    }

    /**
     * Devuelve el identificador del registro.
     *
     * @return el id, o null si todavia no se ha guardado
     */
    public Long getId() {
        return id;
    }

    /**
     * Asigna el identificador del registro.
     *
     * @param id nuevo identificador
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Devuelve el nombre del registro.
     *
     * @return el nombre
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Asigna el nombre del registro.
     *
     * @param nombre nuevo nombre
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Devuelve la cantidad del registro.
     *
     * @return la cantidad
     */
    public Integer getCantidad() {
        return cantidad;
    }

    /**
     * Asigna la cantidad del registro.
     *
     * @param cantidad nueva cantidad
     */
    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }
}
