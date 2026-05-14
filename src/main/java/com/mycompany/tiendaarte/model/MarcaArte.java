/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tiendaarte.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Entidad que representa las marcas de los materiales de arte.
 * Ejemplos: Faber-Castell, Prismacolor, etc
 * Relación: Una MarcaArte tiene MUCHOS MaterialArte (Uno a Muchos).
 */
@Entity
@Table(name = "marca_arte")
public class MarcaArte {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_marca")
    private Long idMarca;

    @Column(name = "nombre_marca", nullable = false, length = 100)
    private String nombreMarca;

    @Column(name = "pais_origen_marca", length = 80)
    private String paisOrigenMarca;

    @Column(name = "anio_fundacion_marca")
    private Integer anioFundacionMarca;

    @Column(name = "descripcion_marca", columnDefinition = "TEXT")
    private String descripcionMarca;

    @Column(name = "sitio_web_marca", length = 150)
    private String sitioWebMarca;

    @OneToMany(mappedBy = "marcaArte", fetch = FetchType.LAZY)
    private List<MaterialArte> materiales = new ArrayList<>();

    // -- Constructores ------

    public MarcaArte() {}

    public MarcaArte(String nombreMarca, String paisOrigenMarca,
                     Integer anioFundacionMarca, String descripcionMarca,
                     String sitioWebMarca) {
        this.nombreMarca         = nombreMarca;
        this.paisOrigenMarca     = paisOrigenMarca;
        this.anioFundacionMarca  = anioFundacionMarca;
        this.descripcionMarca    = descripcionMarca;
        this.sitioWebMarca       = sitioWebMarca;
    }

    // -- Getters y Setters -------

    public Long   getIdMarca()                          { return idMarca; }
    public void   setIdMarca(Long v)                    { this.idMarca = v; }

    public String getNombreMarca()                      { return nombreMarca; }
    public void   setNombreMarca(String v)              { this.nombreMarca = v; }

    public String getPaisOrigenMarca()                  { return paisOrigenMarca; }
    public void   setPaisOrigenMarca(String v)          { this.paisOrigenMarca = v; }

    public Integer getAnioFundacionMarca()              { return anioFundacionMarca; }
    public void    setAnioFundacionMarca(Integer v)     { this.anioFundacionMarca = v; }

    public String getDescripcionMarca()                 { return descripcionMarca; }
    public void   setDescripcionMarca(String v)         { this.descripcionMarca = v; }

    public String getSitioWebMarca()                    { return sitioWebMarca; }
    public void   setSitioWebMarca(String v)            { this.sitioWebMarca = v; }

    public List<MaterialArte> getMateriales()           { return materiales; }
    public void setMateriales(List<MaterialArte> v)     { this.materiales = v; }

    @Override
    public String toString() {
        return "MarcaArte{id=" + idMarca + ", nombre='" + nombreMarca
               + "', pais='" + paisOrigenMarca + "'}";
    }
}