package com.mycompany.tiendaarte.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Entidad que define la línea de producto a la que pertenece un material de arte.
 * Ejemplos: Línea Profesional, Línea Estudio, Línea Escolar.
 * Determina el nivel de calidad y el público objetivo del material.
 * Relación: Una LineaProducto contiene MUCHOS MaterialArte (Uno a Muchos).
 */
@Entity
@Table(name = "linea_producto")
public class LineaProducto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_linea")
    private Long idLinea;

    @Column(name = "nombre_linea", nullable = false, length = 100)
    private String nombreLinea;

    @Column(name = "descripcion_linea", columnDefinition = "TEXT")
    private String descripcionLinea;

    @Column(name = "nivel_calidad_linea", length = 50)
    private String nivelCalidadLinea;

    @Column(name = "publico_objetivo_linea", length = 150)
    private String publicoObjetivoLinea;

    @Column(name = "rango_precio_linea", length = 50)
    private String rangoPrecioLinea;

    @OneToMany(mappedBy = "lineaProducto", fetch = FetchType.LAZY)
    private List<MaterialArte> materiales = new ArrayList<>();

    // --Constructores ---------
    public LineaProducto() {}

    public LineaProducto(String nombreLinea, String descripcionLinea,
                         String nivelCalidadLinea, String publicoObjetivoLinea,
                         String rangoPrecioLinea) {
        this.nombreLinea         = nombreLinea;
        this.descripcionLinea    = descripcionLinea;
        this.nivelCalidadLinea   = nivelCalidadLinea;
        this.publicoObjetivoLinea = publicoObjetivoLinea;
        this.rangoPrecioLinea    = rangoPrecioLinea;
    }

    // --- Getters y Setters ----------------

    public Long   getIdLinea()                           { return idLinea; }
    public void   setIdLinea(Long v)                     { this.idLinea = v; }

    public String getNombreLinea()                       { return nombreLinea; }
    public void   setNombreLinea(String v)               { this.nombreLinea = v; }

    public String getDescripcionLinea()                  { return descripcionLinea; }
    public void   setDescripcionLinea(String v)          { this.descripcionLinea = v; }

    public String getNivelCalidadLinea()                 { return nivelCalidadLinea; }
    public void   setNivelCalidadLinea(String v)         { this.nivelCalidadLinea = v; }

    public String getPublicoObjetivoLinea()              { return publicoObjetivoLinea; }
    public void   setPublicoObjetivoLinea(String v)      { this.publicoObjetivoLinea = v; }

    public String getRangoPrecioLinea()                  { return rangoPrecioLinea; }
    public void   setRangoPrecioLinea(String v)          { this.rangoPrecioLinea = v; }

    public List<MaterialArte> getMateriales()            { return materiales; }
    public void setMateriales(List<MaterialArte> v)      { this.materiales = v; }

    @Override
    public String toString() {
        return "LineaProducto{id=" + idLinea + ", nombre='" + nombreLinea
               + "', calidad='" + nivelCalidadLinea + "'}";
    }
}