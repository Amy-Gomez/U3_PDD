/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tiendaarte.dao;

import com.mycompany.tiendaarte.model.MaterialArte;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import java.math.BigDecimal;
import java.util.List;

/**
 * DAO (Data Access Object) para la entidad MaterialArte.
 * Contiene operaciones de persistencia y cuatro consultas JPQL complejas que 
 * involucran múltiples entidades, filtros, agrupaciones y paginación.
 */
public class MaterialArteDao {

    private final EntityManager em;

    public MaterialArteDao(EntityManager em) {
        this.em = em;
    }

    // --- Operaciones básicas de persistencia -------------------------------

    public void guardar(MaterialArte material) {
        em.persist(material);
    }

    public MaterialArte buscarPorId(Long id) {
        return em.find(MaterialArte.class, id);
    }

    // ============================================================
    // CONSULTA 1 --Materiales por proveedor y categoría
    // Entidades involucradas: MaterialArte, ProveedorArte, CategoriaArte
    // ¿Qué hace? Obtiene todos los materiales suministrados por un proveedor
    //              específico que pertenecen a una categoría concreta,
    //              ordenados por precio ascendente.
    // ============================================================
    public List<MaterialArte> consulta1_MaterialesPorProveedorYCategoria(
            String nombreProveedor, String nombreCategoria) {

        String jpql =
            "SELECT m FROM MaterialArte m " +
            "JOIN m.proveedorArte p " +
            "JOIN m.categoriaArte c " +
            "WHERE p.nombreEmpresaProveedora = :nombreProveedor " +
            "  AND c.nombreCategoria = :nombreCategoria " +
            "ORDER BY m.precioMaterial ASC";

        TypedQuery<MaterialArte> q = em.createQuery(jpql, MaterialArte.class);
        q.setParameter("nombreProveedor", nombreProveedor);
        q.setParameter("nombreCategoria", nombreCategoria);
        return q.getResultList();
    }

    // ============================================================
    // CONSULTA 2 --Materiales con bajo inventario por categoría y almacén
    // Entidades involucradas: MaterialArte, CategoriaArte, Almacen
    // Descripción: Obtiene los materiales cuyo inventario está por debajo de un
    //              umbral dado, pertenecientes a una categoría específica (por id),
    //              y que estén registrados en al menos un almacén.
    //              Ordenados por inventario ascendente (peor situación primero).
    // ============================================================
    public List<MaterialArte> consulta2_BajoInventarioPorCategoriaYAlmacen(
            int umbralInventario, Long idCategoria) {

        String jpql =
            "SELECT DISTINCT m FROM MaterialArte m " +
            "JOIN m.almacenes a " +
            "JOIN m.categoriaArte c " +
            "WHERE m.inventarioMaterial < :umbral " +
            "  AND c.idCategoria = :idCategoria " +
            "ORDER BY m.inventarioMaterial ASC";

        TypedQuery<MaterialArte> q = em.createQuery(jpql, MaterialArte.class);
        q.setParameter("umbral",      umbralInventario);
        q.setParameter("idCategoria", idCategoria);
        return q.getResultList();
    }

    // ============================================================
    // CONSULTA 3 --Promedio de precio y conteo por marca (HAVING + paginación)
    // Entidades involucradas: MaterialArte, MarcaArte
    // Qué hace? Agrupa los materiales por marca, calcula el precio promedio y 
    //           la cantidad de materiales por marca. Solo retorna marcas cuyo 
    //           precio promedio supere el valor indicado. Aplica paginación
    //           (página y tamaño de página).
    // Devuelve: Object[] → [0]=nombreMarca, [1]=avgPrecio, [2]=countMateriales
    // ============================================================
    public List<Object[]> consulta3_PromedioPrecioPorMarca(
            BigDecimal precioMinimoPromedio, int pagina, int tamanioPagina) {

        String jpql =
            "SELECT m.marcaArte.nombreMarca, " +
            "       AVG(m.precioMaterial), " +
            "       COUNT(m) " +
            "FROM MaterialArte m " +
            "GROUP BY m.marcaArte.nombreMarca " +
            "HAVING AVG(m.precioMaterial) > :precioMin " +
            "ORDER BY AVG(m.precioMaterial) DESC";

        TypedQuery<Object[]> q = em.createQuery(jpql, Object[].class);
        q.setParameter("precioMin", precioMinimoPromedio);
        q.setFirstResult(pagina * tamanioPagina);   // Paginación: offset
        q.setMaxResults(tamanioPagina);              // Paginación: límite
        return q.getResultList();
    }

    // ============================================================
    // CONSULTA 4 --Materialees por técnica artística y línea de producto (paginación)
    // Entidades involucradas: MaterialArte, TecnicaArtistica, LineaProducto
    // Descripción: Obtiene los materiales compatibles con una técnica artística
    //              específica y que pertenezcan a una línea de producto concreta
    //              (ej. "Línea Profesional"). Ordenados por precio descendente.
    //              Aplica paginación para controlar el volumen de resultados.
    // ============================================================
    public List<MaterialArte> consulta4_MaterialesPorTecnicaYLinea(
            String nombreTecnica, String nombreLinea, int pagina, int tamanioPagina) {

        String jpql =
            "SELECT DISTINCT m FROM MaterialArte m " +
            "JOIN m.tecnicas t " +
            "JOIN m.lineaProducto l " +
            "WHERE t.nombreTecnica = :nombreTecnica " +
            "  AND l.nombreLinea   = :nombreLinea " +
            "ORDER BY m.precioMaterial DESC";

        TypedQuery<MaterialArte> q = em.createQuery(jpql, MaterialArte.class);
        q.setParameter("nombreTecnica", nombreTecnica);
        q.setParameter("nombreLinea",   nombreLinea);
        q.setFirstResult(pagina * tamanioPagina);
        q.setMaxResults(tamanioPagina);
        return q.getResultList();
    }
}