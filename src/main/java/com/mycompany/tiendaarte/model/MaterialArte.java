/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tiendaarte.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * Entidad principal que representa un material de arte registrado en el sistema.
 * Centraliza todas las relaciones del modelo:
 *   - ManyToOne -> CategoriaArte, ProveedorArte, MarcaArte, Presentacion, LineaProducto
 *   - ManyToMany (dueño) -> Almacen (tabla: material_almacen)
 *   - ManyToMany (dueño) -> TecnicaArtistica (tabla: material_tecnica)
 */
@Entity
@Table(name = "material_arte")
public class MaterialArte {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_material")
    private Long idMaterial;

    @Column(name = "nombre_material", nullable = false, length = 150)
    private String nombreMaterial;

    @Column(name = "descripcion_material", columnDefinition = "TEXT")
    private String descripcionMaterial;

    @Column(name = "precio_material", precision = 10, scale = 2, nullable = false)
    private BigDecimal precioMaterial;

    @Column(name = "inventario_material", nullable = false)
    private Integer inventarioMaterial;

    @Column(name = "sku_material", unique = true, length = 50)
    private String skuMaterial;

    @Column(name = "color_material", length = 80)
    private String colorMaterial;

    // ====== Relaciones Muchos a Uno =========

    /** Muchos materiales pertenecen a una sola categoría */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "fk_id_categoria", nullable = false)
    private CategoriaArte categoriaArte;

    /** Muchos materiales son suministrados por un proveedor */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "fk_id_proveedor", nullable = false)
    private ProveedorArte proveedorArte;

    /** Muchos materiales pertenecen a una marca */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "fk_id_marca", nullable = false)
    private MarcaArte marcaArte;

    /** Muchos materiales comparten la misma presentación */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "fk_id_presentacion", nullable = false)
    private Presentacion presentacion;

    /** Muchos materiales pertenecen a una línea de producto */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "fk_id_linea", nullable = false)
    private LineaProducto lineaProducto;

    // == Relaciones Muchos a Muchos (este lado es el dueño) ======

    /**
     * Un material puede estar en varios almacenes, y un almacén contiene muchos materiales.
     * Tabla intermedia: material_almacen
     */
    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "material_almacen",
        joinColumns        = @JoinColumn(name = "fk_id_material"),
        inverseJoinColumns = @JoinColumn(name = "fk_id_almacen")
    )
    private List<Almacen> almacenes = new ArrayList<>();

    /**
     * Un material puede usarse en varias técnicas artísticas,
     * y una técnica puede requerir varios materiales.
     * Tabla intermedia: material_tecnica
     */
    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "material_tecnica",
        joinColumns        = @JoinColumn(name = "fk_id_material"),
        inverseJoinColumns = @JoinColumn(name = "fk_id_tecnica")
    )
    private List<TecnicaArtistica> tecnicas = new ArrayList<>();

   

    public MaterialArte() {}

    public MaterialArte(String nombreMaterial, String descripcionMaterial,
                        BigDecimal precioMaterial, Integer inventarioMaterial,
                        String skuMaterial, String colorMaterial) {
        this.nombreMaterial      = nombreMaterial;
        this.descripcionMaterial = descripcionMaterial;
        this.precioMaterial      = precioMaterial;
        this.inventarioMaterial  = inventarioMaterial;
        this.skuMaterial         = skuMaterial;
        this.colorMaterial       = colorMaterial;
    }

   

    public Long       getIdMaterial()                        { return idMaterial; }
    public void       setIdMaterial(Long v)                  { this.idMaterial = v; }

    public String     getNombreMaterial()                    { return nombreMaterial; }
    public void       setNombreMaterial(String v)            { this.nombreMaterial = v; }

    public String     getDescripcionMaterial()               { return descripcionMaterial; }
    public void       setDescripcionMaterial(String v)       { this.descripcionMaterial = v; }

    public BigDecimal getPrecioMaterial()                    { return precioMaterial; }
    public void       setPrecioMaterial(BigDecimal v)        { this.precioMaterial = v; }

    public Integer    getInventarioMaterial()                { return inventarioMaterial; }
    public void       setInventarioMaterial(Integer v)       { this.inventarioMaterial = v; }

    public String     getSkuMaterial()                       { return skuMaterial; }
    public void       setSkuMaterial(String v)               { this.skuMaterial = v; }

    public String     getColorMaterial()                     { return colorMaterial; }
    public void       setColorMaterial(String v)             { this.colorMaterial = v; }

    public CategoriaArte    getCategoriaArte()               { return categoriaArte; }
    public void             setCategoriaArte(CategoriaArte v){ this.categoriaArte = v; }

    public ProveedorArte    getProveedorArte()               { return proveedorArte; }
    public void             setProveedorArte(ProveedorArte v){ this.proveedorArte = v; }

    public MarcaArte        getMarcaArte()                   { return marcaArte; }
    public void             setMarcaArte(MarcaArte v)        { this.marcaArte = v; }

    public Presentacion     getPresentacion()                { return presentacion; }
    public void             setPresentacion(Presentacion v)  { this.presentacion = v; }

    public LineaProducto    getLineaProducto()               { return lineaProducto; }
    public void             setLineaProducto(LineaProducto v){ this.lineaProducto = v; }

    public List<Almacen>         getAlmacenes()              { return almacenes; }
    public void                  setAlmacenes(List<Almacen> v){ this.almacenes = v; }

    public List<TecnicaArtistica> getTecnicas()              { return tecnicas; }
    public void                   setTecnicas(List<TecnicaArtistica> v){ this.tecnicas = v; }

    // -- Helper para agregar almacén --
    public void agregarAlmacen(Almacen a) {
        almacenes.add(a);
    }

    //  Helper para agregar técnica 
    public void agregarTecnica(TecnicaArtistica t) {
        tecnicas.add(t);
    }

    @Override
    public String toString() {
        return "MaterialArte{id=" + idMaterial
               + ", nombre='" + nombreMaterial + "'"
               + ", precio=" + precioMaterial
               + ", inventario=" + inventarioMaterial + "}";
    }
}