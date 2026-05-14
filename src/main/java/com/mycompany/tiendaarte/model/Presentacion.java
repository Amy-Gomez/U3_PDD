/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tiendaarte.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Entidad que define cómo viene físicamente un material de arte.
 * Ejemplo: Tubo de 20ml, Set de 12 piezas, Frasco de 250ml, Pliego individual.
 * Relación: Una Presentacion se aplica a MUCHOS MaterialArte (Uno a Muchos).
 *           Cada MaterialArte tiene UNA única Presentacion.
 */
@Entity
@Table(name = "presentacion")
public class Presentacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_presentacion")
    private Long idPresentacion;

    @Column(name = "tipo_presentacion", nullable = false, length = 100)
    private String tipoPresentacion;

    @Column(name = "descripcion_presentacion", columnDefinition = "TEXT")
    private String descripcionPresentacion;

    @Column(name = "unidad_medida_presentacion", length = 30)
    private String unidadMedidaPresentacion;

    @Column(name = "cantidad_por_presentacion")
    private Integer cantidadPorPresentacion;

    @Column(name = "es_set_presentacion")
    private Boolean esSetPresentacion;

    @OneToMany(mappedBy = "presentacion", fetch = FetchType.LAZY)
    private List<MaterialArte> materiales = new ArrayList<>();

    // -- Constructores --

    public Presentacion() {}

    public Presentacion(String tipoPresentacion, String descripcionPresentacion,
                        String unidadMedidaPresentacion, Integer cantidadPorPresentacion,
                        Boolean esSetPresentacion) {
        this.tipoPresentacion         = tipoPresentacion;
        this.descripcionPresentacion  = descripcionPresentacion;
        this.unidadMedidaPresentacion = unidadMedidaPresentacion;
        this.cantidadPorPresentacion  = cantidadPorPresentacion;
        this.esSetPresentacion        = esSetPresentacion;
    }

    // -- Getters y Setters --

    public Long   getIdPresentacion()                        { return idPresentacion; }
    public void   setIdPresentacion(Long v)                  { this.idPresentacion = v; }

    public String getTipoPresentacion()                      { return tipoPresentacion; }
    public void   setTipoPresentacion(String v)              { this.tipoPresentacion = v; }

    public String getDescripcionPresentacion()               { return descripcionPresentacion; }
    public void   setDescripcionPresentacion(String v)       { this.descripcionPresentacion = v; }

    public String getUnidadMedidaPresentacion()              { return unidadMedidaPresentacion; }
    public void   setUnidadMedidaPresentacion(String v)      { this.unidadMedidaPresentacion = v; }

    public Integer getCantidadPorPresentacion()              { return cantidadPorPresentacion; }
    public void    setCantidadPorPresentacion(Integer v)     { this.cantidadPorPresentacion = v; }

    public Boolean getEsSetPresentacion()                    { return esSetPresentacion; }
    public void    setEsSetPresentacion(Boolean v)           { this.esSetPresentacion = v; }

    public List<MaterialArte> getMateriales()                { return materiales; }
    public void setMateriales(List<MaterialArte> v)          { this.materiales = v; }

    @Override
    public String toString() {
        return "Presentacion{id=" + idPresentacion + ", tipo='" + tipoPresentacion
               + "', cantidad=" + cantidadPorPresentacion + "}";
    }
}