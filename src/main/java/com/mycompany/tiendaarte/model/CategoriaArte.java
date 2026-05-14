/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tiendaarte.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Entidad que representa las categorías de materiales de arte.
 * Ejemplos: Pinturas al óleo, Acuarelas, Lápices y Grafito, Pinceles, Papeles.
 * Relación: Una CategoriaArte tiene MUCHOS MaterialArte (Uno a Muchos).
 */
@Entity
@Table(name = "categoria_arte")
public class CategoriaArte {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_categoria")
    private Long idCategoria;

    @Column(name = "nombre_categoria", nullable = false, length = 100)
    private String nombreCategoria;

    @Column(name = "descripcion_categoria", columnDefinition = "TEXT")
    private String descripcionCategoria;

    @Column(name = "codigo_categoria", unique = true, length = 20)
    private String codigoCategoria;

    @OneToMany(mappedBy = "categoriaArte", fetch = FetchType.LAZY)
    private List<MaterialArte> materiales = new ArrayList<>();

   

    public CategoriaArte() {}

    public CategoriaArte(String nombreCategoria, String descripcionCategoria, String codigoCategoria) {
        this.nombreCategoria    = nombreCategoria;
        this.descripcionCategoria = descripcionCategoria;
        this.codigoCategoria    = codigoCategoria;
    }


    public Long getIdCategoria()                        { return idCategoria; }
    public void setIdCategoria(Long idCategoria)        { this.idCategoria = idCategoria; }

    public String getNombreCategoria()                      { return nombreCategoria; }
    public void   setNombreCategoria(String v)              { this.nombreCategoria = v; }

    public String getDescripcionCategoria()                 { return descripcionCategoria; }
    public void   setDescripcionCategoria(String v)         { this.descripcionCategoria = v; }

    public String getCodigoCategoria()                      { return codigoCategoria; }
    public void   setCodigoCategoria(String v)              { this.codigoCategoria = v; }

    public List<MaterialArte> getMateriales()               { return materiales; }
    public void setMateriales(List<MaterialArte> v)         { this.materiales = v; }

    @Override
    public String toString() {
        return "CategoriaArte{id=" + idCategoria + ", nombre='" + nombreCategoria + "'}";
    }
}
