/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tiendaarte.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Entidad que representa los almacenes físicos donde se guarda el inventario
 * de materiales de arte.
 * Ejemplos: Bodega Norte Guayaquil, Tienda Centro Guayaquil, etc.
 * Relación: Un Almacen contiene MUCHOS MaterialArte,  y un MaterialArte puede
 *            estar en MUCHOS Almacenes (Muchos a Muchos).
 *           La tabla intermedia se llama "material_almacen".
 */
@Entity
@Table(name = "almacen")
public class Almacen {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_almacen")
    private Long idAlmacen;

    @Column(name = "nombre_almacen", nullable = false, length = 100)
    private String nombreAlmacen;

    @Column(name = "ubicacion_almacen", length = 250)
    private String ubicacionAlmacen;

    @Column(name = "capacidad_almacen")
    private Integer capacidadAlmacen;

    @Column(name = "responsable_almacen", length = 100)
    private String responsableAlmacen;

    @Column(name = "telefono_almacen", length = 25)
    private String telefonoAlmacen;

    // Lado inverso de la relación Muchos a Muchos (dueño: MaterialArte)
    @ManyToMany(mappedBy = "almacenes", fetch = FetchType.LAZY)
    private List<MaterialArte> materiales = new ArrayList<>();

    // -- Constructores --------------------------

    public Almacen() {}

    public Almacen(String nombreAlmacen, String ubicacionAlmacen,
                   Integer capacidadAlmacen, String responsableAlmacen,
                   String telefonoAlmacen) {
        this.nombreAlmacen      = nombreAlmacen;
        this.ubicacionAlmacen   = ubicacionAlmacen;
        this.capacidadAlmacen   = capacidadAlmacen;
        this.responsableAlmacen = responsableAlmacen;
        this.telefonoAlmacen    = telefonoAlmacen;
    }

    // -- Getters y Setters ------------

    public Long    getIdAlmacen()                        { return idAlmacen; }
    public void    setIdAlmacen(Long v)                  { this.idAlmacen = v; }

    public String  getNombreAlmacen()                    { return nombreAlmacen; }
    public void    setNombreAlmacen(String v)            { this.nombreAlmacen = v; }

    public String  getUbicacionAlmacen()                 { return ubicacionAlmacen; }
    public void    setUbicacionAlmacen(String v)         { this.ubicacionAlmacen = v; }

    public Integer getCapacidadAlmacen()                 { return capacidadAlmacen; }
    public void    setCapacidadAlmacen(Integer v)        { this.capacidadAlmacen = v; }

    public String  getResponsableAlmacen()               { return responsableAlmacen; }
    public void    setResponsableAlmacen(String v)       { this.responsableAlmacen = v; }

    public String  getTelefonoAlmacen()                  { return telefonoAlmacen; }
    public void    setTelefonoAlmacen(String v)          { this.telefonoAlmacen = v; }

    public List<MaterialArte> getMateriales()            { return materiales; }
    public void setMateriales(List<MaterialArte> v)      { this.materiales = v; }

    @Override
    public String toString() {
        return "Almacen{id=" + idAlmacen + ", nombre='" + nombreAlmacen
               + "', capacidad=" + capacidadAlmacen + "}";
    }
}