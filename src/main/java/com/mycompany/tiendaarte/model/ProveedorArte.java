/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tiendaarte.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Entidad que representa a los proveedores de materiales de arte.
 * Relación: Un ProveedorArte suministra MUCHOS MaterialArte (Uno a Muchos).
 */
@Entity
@Table(name = "proveedor_arte")
public class ProveedorArte {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_proveedor")
    private Long idProveedor;

    @Column(name = "nombre_empresa_proveedora", nullable = false, length = 150)
    private String nombreEmpresaProveedora;

    @Column(name = "contacto_proveedor", length = 100)
    private String contactoProveedor;

    @Column(name = "telefono_proveedor", length = 25)
    private String telefonoProveedor;

    @Column(name = "correo_proveedor", length = 120)
    private String correoProveedor;

    @Column(name = "direccion_proveedor", length = 250)
    private String direccionProveedor;

    @Column(name = "pais_proveedor", length = 60)
    private String paisProveedor;

    @OneToMany(mappedBy = "proveedorArte", fetch = FetchType.LAZY)
    private List<MaterialArte> materiales = new ArrayList<>();

    // -- Constructores --

    public ProveedorArte() {}

    public ProveedorArte(String nombreEmpresaProveedora, String contactoProveedor,
                         String telefonoProveedor, String correoProveedor,
                         String direccionProveedor, String paisProveedor) {
        this.nombreEmpresaProveedora = nombreEmpresaProveedora;
        this.contactoProveedor       = contactoProveedor;
        this.telefonoProveedor       = telefonoProveedor;
        this.correoProveedor         = correoProveedor;
        this.direccionProveedor      = direccionProveedor;
        this.paisProveedor           = paisProveedor;
    }

    // -- Getters y Setters --

    public Long getIdProveedor()                          { return idProveedor; }
    public void setIdProveedor(Long v)                    { this.idProveedor = v; }

    public String getNombreEmpresaProveedora()            { return nombreEmpresaProveedora; }
    public void   setNombreEmpresaProveedora(String v)    { this.nombreEmpresaProveedora = v; }

    public String getContactoProveedor()                  { return contactoProveedor; }
    public void   setContactoProveedor(String v)          { this.contactoProveedor = v; }

    public String getTelefonoProveedor()                  { return telefonoProveedor; }
    public void   setTelefonoProveedor(String v)          { this.telefonoProveedor = v; }

    public String getCorreoProveedor()                    { return correoProveedor; }
    public void   setCorreoProveedor(String v)            { this.correoProveedor = v; }

    public String getDireccionProveedor()                 { return direccionProveedor; }
    public void   setDireccionProveedor(String v)         { this.direccionProveedor = v; }

    public String getPaisProveedor()                      { return paisProveedor; }
    public void   setPaisProveedor(String v)              { this.paisProveedor = v; }

    public List<MaterialArte> getMateriales()             { return materiales; }
    public void setMateriales(List<MaterialArte> v)       { this.materiales = v; }

    @Override
    public String toString() {
        return "ProveedorArte{id=" + idProveedor + ", empresa='" + nombreEmpresaProveedora + "'}";
    }
}