/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tiendaarte.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Entidad que representa las técnicas artísticas para las que se usa un material.
 * Ejemplos: Pintura al Óleo, Acuarela, Dibujo Técnico, Pastel.
 * Relación: Una TecnicaArtistica puede aplicarse a MUCHOS MaterialArte,
 *           y un MaterialArte puede usarse en MUCHAS TecnicaArtistica (Muchos a Muchos).
 */
@Entity
@Table(name = "tecnica_artistica")
public class TecnicaArtistica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_tecnica")
    private Long idTecnica;

    @Column(name = "nombre_tecnica", nullable = false, length = 100)
    private String nombreTecnica;

    @Column(name = "descripcion_tecnica", columnDefinition = "TEXT")
    private String descripcionTecnica;

    @Column(name = "nivel_dificultad_tecnica", length = 30)
    private String nivelDificultadTecnica;

    @Column(name = "soporte_recomendado_tecnica", length = 150)
    private String soporteRecomendadoTecnica;

    @Column(name = "tiempo_secado_tecnica", length = 60)
    private String tiempoSecadoTecnica;

    @ManyToMany(mappedBy = "tecnicas", fetch = FetchType.LAZY)
    private List<MaterialArte> materiales = new ArrayList<>();

    // -- Constructores --

    public TecnicaArtistica() {}

    public TecnicaArtistica(String nombreTecnica, String descripcionTecnica,
                             String nivelDificultadTecnica, String soporteRecomendadoTecnica,
                             String tiempoSecadoTecnica) {
        this.nombreTecnica           = nombreTecnica;
        this.descripcionTecnica      = descripcionTecnica;
        this.nivelDificultadTecnica  = nivelDificultadTecnica;
        this.soporteRecomendadoTecnica = soporteRecomendadoTecnica;
        this.tiempoSecadoTecnica     = tiempoSecadoTecnica;
    }

    // -- Getters y Setters --

    public Long   getIdTecnica()                              { return idTecnica; }
    public void   setIdTecnica(Long v)                        { this.idTecnica = v; }

    public String getNombreTecnica()                          { return nombreTecnica; }
    public void   setNombreTecnica(String v)                  { this.nombreTecnica = v; }

    public String getDescripcionTecnica()                     { return descripcionTecnica; }
    public void   setDescripcionTecnica(String v)             { this.descripcionTecnica = v; }

    public String getNivelDificultadTecnica()                 { return nivelDificultadTecnica; }
    public void   setNivelDificultadTecnica(String v)         { this.nivelDificultadTecnica = v; }

    public String getSoporteRecomendadoTecnica()              { return soporteRecomendadoTecnica; }
    public void   setSoporteRecomendadoTecnica(String v)      { this.soporteRecomendadoTecnica = v; }

    public String getTiempoSecadoTecnica()                    { return tiempoSecadoTecnica; }
    public void   setTiempoSecadoTecnica(String v)            { this.tiempoSecadoTecnica = v; }

    public List<MaterialArte> getMateriales()                 { return materiales; }
    public void setMateriales(List<MaterialArte> v)           { this.materiales = v; }

    @Override
    public String toString() {
        return "TecnicaArtistica{id=" + idTecnica + ", nombre='" + nombreTecnica
               + "', dificultad='" + nivelDificultadTecnica + "'}";
    }
}