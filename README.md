# Proyecto Tienda de Arte (Modelo de datos con JPA/Hibernate)

**Nombre:** Amy Gómez   
**Carrera:** Ingeniería en Software  
**Asignatura:** Persistencia de datos  
**Fecha:** 13/05/2026  
**Unidad:** Tercera unidad

---

## Descripción

Este proyecto implementa un modelo de datos orientado a objetos para una tienda de materiales de arte, utilizando el enfoque de mapeo objeto-relacional (ORM) mediante JPA (Jakarta Persistence API) con Hibernate 7 como proveedor y PostgreSQL como sistema gestor de base de datos.

El sistema modela 8 entidades del dominio (materiales, categorías, proveedores, marcas, presentaciones, líneas de producto, técnicas artísticas y almacenes), establece las relaciones entre ellas y ejecuta **4 consultas JPQL** complejas que incluyen JOINs múltiples, funciones de agregación, paginación y filtrado avanzado.

---

## Herramientas usadas

* **JDK 25**
* **Hibernate 7** (proveedor JPA)
* **Jakarta Persistence API**
* **PostgreSQL** (base de datos relacional)
* **Maven** (gestor de dependencias)
* **pgAdmin 4** (administración de la base de datos)

---

## Estructura del proyecto

```
tiendaarte/
├── src/
│   └── com.mycompany.tiendaarte/
│       ├── main/
│   └── com.mycompany.tiendaarte.dao/
│       ├── MaterialArteDAO.java
│   └── com.mycompany.tiendaarte.model/
│       │       │   └── Almacen.javax
│       │       │   ├── CategoriaArte.java
│       │       │   ├── LineaProducto.java
│       │       │   ├── MarcaArte.java
│       │       │   ├── LineaProducto.java
│       │       │   ├── Presentacion.java
│       │       │   ├── ProveedorArte.java
│       │       │   ├── TecnicaArtistica.java
│       │       └── 
│       └── Other sources/
│           └── META-INF/
│               └── persistence.xml
└── pom.xml
```

---

## Entidades del modelo

El dominio cuenta con 8 entidades. `MaterialArte` es la entidad central y referencia a las demás:

| Entidad | Tipo de relación con MaterialArte |
|---|---|
| `CategoriaArte` | Uno a muchos (1:N) |
| `ProveedorArte` | Uno a muchos (1:N) |
| `MarcaArte` | Uno a muchos (1:N) |
| `Presentacion` | Uno a muchos (1:N) |
| `LineaProducto` | Uno a muchos (1:N) |
| `TecnicaArtistica` | Muchos a muchos (N:M) → tabla `material_tecnica` |
| `Almacen` | Muchos a muchos (N:M) → tabla `material_almacen` |

---

## Consultas JPQL implementadas

| # | Descripción | Entidades involucradas | Características |
|---|---|---|---|
| 1 | Materiales por proveedor y categoría | MaterialArte + ProveedorArte + CategoriaArte | JOIN doble, filtro compuesto, ORDER BY |
| 2 | Bajo inventario por categoría y almacén | MaterialArte + CategoriaArte + Almacen | JOIN N:M, DISTINCT, ORDER BY |
| 3 | Promedio de precio por marca | MaterialArte + MarcaArte | GROUP BY, AVG(), HAVING, paginación |
| 4 | Materiales por técnica y línea de producto | MaterialArte + TecnicaArtistica + LineaProducto | JOIN N:M + JOIN 1:N, DISTINCT, paginación |

---

## Configuración de la base de datos

El servidor de base de datos debe estar disponible en el puerto **5432** con los siguientes parámetros:

* **Database Name:** `galeria_arte`
* **User:** `postgres`
* **Password:** `admin123`

### Creación de la base de datos en pgAdmin 4

1. Clic derecho sobre el servidor PostgreSQL.
2. Seleccionar `Create > Database`.
3. Establecer el nombre `galeria_arte` y guardar.

> **Nota:** La estructura de tablas se genera automáticamente al ejecutar el proyecto gracias a la propiedad `hibernate.hbm2ddl.auto = create` en `persistence.xml`. No es necesario ejecutar scripts DDL manualmente.

---

## Configuración JPA (`persistence.xml`)

El archivo `persistence.xml` debe encontrarse en `src/main/resources/META-INF/`. Usar `RESOURCE_LOCAL` (sin servidor de aplicaciones):

```xml
<persistence-unit name="tiendaArtePU" transaction-type="RESOURCE_LOCAL">
    <provider>org.hibernate.jpa.HibernatePersistenceProvider</provider>
    <class>com.mycompany.tiendaarte.model.CategoriaArte</class>
    <class>com.mycompany.tiendaarte.model.MaterialArte</class>
    <!-- resto de clases -->
    <properties>
        <property name="jakarta.persistence.jdbc.url"
                  value="jdbc:postgresql://localhost:5432/galeria_arte"/>
        <property name="jakarta.persistence.jdbc.user" value="postgres"/>
        <property name="jakarta.persistence.jdbc.password" value="admin123"/>
        <property name="hibernate.hbm2ddl.auto" value="create"/>
        <property name="hibernate.show_sql" value="true"/>
    </properties>
</persistence-unit>
```

---

## Dependencias Maven (`pom.xml`)

Las dependencias mínimas requeridas son:

```xml
<!-- Hibernate ORM con soporte Jakarta -->
<dependency>
    <groupId>org.hibernate.orm</groupId>
    <artifactId>hibernate-core</artifactId>
    <version>7.0.0.Final</version>
</dependency>

<!-- Driver JDBC de PostgreSQL -->
<dependency>
    <groupId>org.postgresql</groupId>
    <artifactId>postgresql</artifactId>
    <version>42.7.3</version>
</dependency>
```

---

## Cómo ejecutar el proyecto

1. Clonar el repositorio y abrir el proyecto en su IDE (IntelliJ IDEA o NetBeans).
2. Asegurarse de que PostgreSQL esté en ejecución y la base de datos `galeria_arte` exista.
3. Verificar que las credenciales en `persistence.xml` coincidan con tu entorno.
4. Ejecutar `Main.java`. Hibernate creará las tablas automáticamente, insertará los datos de prueba y ejecutará las 4 consultas JPQL.
5. Los resultados de cada consulta se imprimen en la consola.

> Al usar `hbm2ddl.auto = create`, cada ejecución **elimina y recrea** las tablas. Cambiar a `update` si se desea preservar los datos entre ejecuciones.

---

## Resultados esperados

Al ejecutar el proyecto se deben observar en consola:

* **Consulta 1:** Sin resultados (ningún material de Winsor & Newton en Pinturas al Óleo en los datos de prueba).
* **Consulta 2:** 2 materiales con bajo inventario en Acuarelas: *Acuarela Violeta Quinacridona DR Estudio* (inv: 35) y *Acuarela Rojo Escarlata DR Profesional* (inv: 48).
* **Consulta 3:** 3 marcas con precio promedio superior a $12: Winsor & Newton ($22,21), Prismacolor ($15,67) y Daler-Rowney ($15,48).
* **Consulta 4:** Sin resultados (ningún material de técnica Acuarela en Línea Profesional en los datos de prueba).
* Mensaje final: `BUILD SUCCESS`
