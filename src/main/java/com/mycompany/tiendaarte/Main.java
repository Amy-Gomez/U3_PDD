/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tiendaarte;

import com.mycompany.tiendaarte.model.Almacen;
import com.mycompany.tiendaarte.dao.MaterialArteDao;
import com.mycompany.tiendaarte.model.*;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.math.BigDecimal;
import java.util.List;


public class Main {

    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("tiendaArtePU");
        EntityManager em = emf.createEntityManager();

        try {
            // -- 1. Insertar datos ---------------------------------
            insertar(em);

            // -- 2. Ejecutar consultas JPQL ----------------------------
            MaterialArteDao dao = new MaterialArteDao(em);
            ejecutarConsultas(dao);

        } finally {
            em.close();
            emf.close();
        }
    }

    // ============================================================
    //  PERSISTENCIA --Poblado de la Base de Datos
    // ============================================================
    private static void insertar(EntityManager em) {
        em.getTransaction().begin();

        // -- Categorías ----------------------------
        CategoriaArte catOleo = new CategoriaArte(
            "Pinturas al Oleo",
            "Pinturas de secado lento a base de pigmentos y aceite de linaza",
            "CAT-OLE");
        CategoriaArte catAcuarela = new CategoriaArte(
            "Acuarelas",
            "Pinturas solubles en agua para tecnicas transparentes",
            "CAT-ACU");
        CategoriaArte catLapices = new CategoriaArte(
            "Lapices y Grafito",
            "Lápices de grafito, de color, carboncillo y pasteles",
            "CAT-LAP");
        CategoriaArte catPinceles = new CategoriaArte(
            "Pinceles Artisticos",
            "Pinceles de pelo natural y sintetico para diversas tecnicas",
            "CAT-PIN");
        CategoriaArte catSoportes = new CategoriaArte(
            "Papeles y Soportes",
            "Papel para acuarela, lienzos estirados, carton prensado",
            "CAT-SOP");

        em.persist(catOleo); em.persist(catAcuarela); em.persist(catLapices);
        em.persist(catPinceles); em.persist(catSoportes);

        // -- Proveedores -----------------------------------------
        ProveedorArte provFC = new ProveedorArte(
            "Faber-Castell Ecuador Cia. Ltda.",
            "Andres Mena", "+593 4 261-0000",
            "ventas.ec@faber-castell.com",
            "Av. De las Americas Km 4, Guayaquil", "Ecuador");
        ProveedorArte provWN = new ProveedorArte(
            "Winsor & Newton Latinoamerica S.A.",
            "Lucia Paredes", "+57 1 312-5500",
            "latam@winsornewton.com",
            "Cra. 50 #89-10, Bogota", "Colombia");
        ProveedorArte provDR = new ProveedorArte(
            "Daler-Rowney Distribuciones Peru S.A.C.",
            "Mario Quispe", "+51 1 719-4400",
            "peru@daler-rowney.com",
            "Av. La Marina 2000, San Miguel, Lima", "Peru");

        em.persist(provFC); em.persist(provWN); em.persist(provDR);

        // -- Marcas -------------
        MarcaArte marcaFC = new MarcaArte(
            "Faber-Castell", "Alemania", 1761,
            "Empresa lider mundial en lapices y materiales de escritura de calidad",
            "https://www.faber-castell.com");
        MarcaArte marcaWN = new MarcaArte(
            "Winsor & Newton", "Reino Unido", 1832,
            "Referente mundial en pinturas artisticas y acuarelas profesionales",
            "https://www.winsornewton.com");
        MarcaArte marcaDR = new MarcaArte(
            "Daler-Rowney", "Reino Unido", 1783,
            "Fabricante de materiales artisticos con más de 200 años de tradicion",
            "https://www.daler-rowney.com");
        MarcaArte marcaPS = new MarcaArte(
            "Prismacolor", "Estados Unidos", 1938,
            "Especialistas en lapices de color y pasteles de alta pigmentacion",
            "https://www.prismacolor.com");

        em.persist(marcaFC); em.persist(marcaWN); em.persist(marcaDR); em.persist(marcaPS);

        // -- Presentaciones ----------------------------------------
        Presentacion presTubo20 = new Presentacion(
            "Tubo de 20ml", "Tubo metalico con tapa de plastico, contenido 20ml",
            "ml", 1, false);
        Presentacion presTubo37 = new Presentacion(
            "Tubo de 37ml", "Tubo metalico grande, contenido 37ml",
            "ml", 1, false);
        Presentacion presSet12 = new Presentacion(
            "Set de 12 Piezas", "Estuche con 12 unidades del mismo tipo de material",
            "unidades", 12, true);
        Presentacion presSet24 = new Presentacion(
            "Set de 24 Piezas", "Estuche con 24 unidades, mayor variedad de colores",
            "unidades", 24, true);
        Presentacion presFrasco = new Presentacion(
            "Frasco de 250ml", "Frasco de vidrio con tapa hermetica, 250ml",
            "ml", 1, false);
        Presentacion presPliego = new Presentacion(
            "Pliego Individual", "Unidad suelta, sin empaque secundario",
            "unidad", 1, false);

        em.persist(presTubo20); em.persist(presTubo37); em.persist(presSet12);
        em.persist(presSet24); em.persist(presFrasco); em.persist(presPliego);

        // -- Líneas de Producto ----------------------------------------
        LineaProducto lineaPro = new LineaProducto(
            "Linea Profesional",
            "Materiales de la mas alta calidad para artistas profesionales y estudios",
            "Premium", "Artistas profesionales y estudios de arte", "$15 - $80");
        LineaProducto lineaEst = new LineaProducto(
            "Linea Estudio",
            "Materiales de buena calidad, equilibrio entre rendimiento y costo",
            "Alta", "Estudiantes avanzados y aficionados serios", "$6 - $20");
        LineaProducto lineaEsc = new LineaProducto(
            "Línea Escolar",
            "Materiales basicos de calidad adecuada para uso educativo",
            "Basica", "Estudiantes escolares y principiantes", "$2 - $8");

        em.persist(lineaPro); em.persist(lineaEst); em.persist(lineaEsc);

        // -- Técnicas Artísticas --------------------------------
        TecnicaArtistica tecOleo = new TecnicaArtistica(
            "Pintura al Oleo",
            "Tecnica con pigmentos en aceite, colores vibrantes y texturas ricas",
            "Intermedio-Avanzado", "Lienzo, tabla, carton preparado",
            "Dias a semanas");
        TecnicaArtistica tecAcuarela = new TecnicaArtistica(
            "Acuarela",
            "Pintura transparente soluble en agua sobre papel especial",
            "Principiante-Avanzado", "Papel de acuarela 200g-600g",
            "Minutos a horas");
        TecnicaArtistica tecDibujo = new TecnicaArtistica(
            "Dibujo Tecnico",
            "Representación precisa de formas, uso de grafito y lapices de color",
            "Principiante-Intermedio", "Papel liso o bond",
            "N/A (no seca)");
        TecnicaArtistica tecPastel = new TecnicaArtistica(
            "Pastel y Carbonilla",
            "Tecnica de medios secos: pasteles, carboncillo y lapices suaves",
            "Principiante-Intermedio", "Papel texturizado o de pastel",
            "N/A (no seca)");
        TecnicaArtistica tecMixta = new TecnicaArtistica(
            "Tecnica Mixta",
            "Combinacion de dos o mas tecnicas en una misma obra",
            "Intermedio-Avanzado", "Lienzo, carton, papel grueso",
            "Variable segun materiales");

        em.persist(tecOleo); em.persist(tecAcuarela); em.persist(tecDibujo);
        em.persist(tecPastel); em.persist(tecMixta);

        // -- Almacenes --------------------------------
        Almacen almBodegaNorte = new Almacen(
            "Bodega Norte Guayaquil",
            "Av. del Periodista 3421, Urdesa Norte, Guayaquil",
            5000, "Carlos Riofrio", "+593 4 288-1100");
        Almacen almTiendaCentro = new Almacen(
            "Tienda Centro Guayaquil",
            "Av. 9 de Octubre 1200, Centro Historico, Guayaquil",
            800, "Sofia Valdez", "+593 4 230-5500");
        Almacen almDepositoSur = new Almacen(
            "Deposito Sur Guayaquil",
            "Av. Juan Tanca Marengo S/N, Sur, Guayaquil",
            3000, "Pedro Montoya", "+593 4 251-7700");

        em.persist(almBodegaNorte); em.persist(almTiendaCentro); em.persist(almDepositoSur);

        // ============================================================
        //  MATERIALES DE ARTE
        // ============================================================

        // -- Pinturas al Óleo ------------------------------------------
        MaterialArte m01 = new MaterialArte(
            "Oleo Blanco Titanio WN Serie 1",
            "Pigmento de alta opacidad, textura suave, secado lento",
            new BigDecimal("18.50"), 85, "WN-OLE-001", "Blanco Titanio");
        m01.setCategoriaArte(catOleo); m01.setProveedorArte(provWN);
        m01.setMarcaArte(marcaWN);     m01.setPresentacion(presTubo20);
        m01.setLineaProducto(lineaPro);
        m01.agregarTecnica(tecOleo); m01.agregarTecnica(tecMixta);
        m01.agregarAlmacen(almBodegaNorte); m01.agregarAlmacen(almTiendaCentro);
        em.persist(m01);

        MaterialArte m02 = new MaterialArte(
            "Oleo Rojo Carmin WN Serie 2",
            "Rojo intenso de alta transparencia, ideal para veladuras",
            new BigDecimal("22.75"), 40, "WN-OLE-002", "Rojo Carmin");
        m02.setCategoriaArte(catOleo); m02.setProveedorArte(provWN);
        m02.setMarcaArte(marcaWN);     m02.setPresentacion(presTubo20);
        m02.setLineaProducto(lineaPro);
        m02.agregarTecnica(tecOleo);
        m02.agregarAlmacen(almBodegaNorte); m02.agregarAlmacen(almTiendaCentro);
        em.persist(m02);

        MaterialArte m03 = new MaterialArte(
            "Oleo Azul Ultramar WN Serie 1",
            "Color profundo y versátil, excelente mezcla con otros colores",
            new BigDecimal("18.50"), 30, "WN-OLE-003", "Azul Ultramar");
        m03.setCategoriaArte(catOleo); m03.setProveedorArte(provWN);
        m03.setMarcaArte(marcaWN);     m03.setPresentacion(presTubo20);
        m03.setLineaProducto(lineaPro);
        m03.agregarTecnica(tecOleo); m03.agregarTecnica(tecMixta);
        m03.agregarAlmacen(almBodegaNorte);
        em.persist(m03);

        MaterialArte m04 = new MaterialArte(
            "Oleo Amarillo Cadmio WN Serie 4",
            "Amarillo opaco de alta saturacion, tono calido",
            new BigDecimal("35.90"), 20, "WN-OLE-004", "Amarillo Cadmio");
        m04.setCategoriaArte(catOleo); m04.setProveedorArte(provWN);
        m04.setMarcaArte(marcaWN);     m04.setPresentacion(presTubo37);
        m04.setLineaProducto(lineaPro);
        m04.agregarTecnica(tecOleo);
        m04.agregarAlmacen(almBodegaNorte); m04.agregarAlmacen(almDepositoSur);
        em.persist(m04);

        MaterialArte m05 = new MaterialArte(
            "Oleo Negro Marfil WN Estudio",
            "Negro suave derivado del hueso calcinado, menor intensidad",
            new BigDecimal("14.00"), 15, "WN-OLE-005", "Negro Marfil");
        m05.setCategoriaArte(catOleo); m05.setProveedorArte(provWN);
        m05.setMarcaArte(marcaWN);     m05.setPresentacion(presTubo20);
        m05.setLineaProducto(lineaEst);
        m05.agregarTecnica(tecOleo);
        m05.agregarAlmacen(almTiendaCentro);
        em.persist(m05);

        // -- Acuarelas ---------------------------------------
        MaterialArte m06 = new MaterialArte(
            "Acuarela Azul Cerúleo DR Profesional",
            "Azul cielo suave, alta transparencia, lightfastness I",
            new BigDecimal("19.80"), 55, "DR-ACU-001", "Azul Cerúleo");
        m06.setCategoriaArte(catAcuarela); m06.setProveedorArte(provDR);
        m06.setMarcaArte(marcaDR);         m06.setPresentacion(presTubo20);
        m06.setLineaProducto(lineaPro);
        m06.agregarTecnica(tecAcuarela); m06.agregarTecnica(tecMixta);
        m06.agregarAlmacen(almBodegaNorte); m06.agregarAlmacen(almTiendaCentro);
        em.persist(m06);

        MaterialArte m07 = new MaterialArte(
            "Acuarela Rojo Escarlata DR Profesional",
            "Rojo cálido y brillante, excelente flujo sobre papel húmedo",
            new BigDecimal("19.80"), 48, "DR-ACU-002", "Rojo Escarlata");
        m07.setCategoriaArte(catAcuarela); m07.setProveedorArte(provDR);
        m07.setMarcaArte(marcaDR);         m07.setPresentacion(presTubo20);
        m07.setLineaProducto(lineaPro);
        m07.agregarTecnica(tecAcuarela); m07.agregarTecnica(tecMixta);
        m07.agregarAlmacen(almBodegaNorte); m07.agregarAlmacen(almTiendaCentro);
        em.persist(m07);

        MaterialArte m08 = new MaterialArte(
            "Acuarela Verde Viridiana DR Estudio",
            "Verde azulado translucido, ideal para paisajes naturales",
            new BigDecimal("12.50"), 62, "DR-ACU-003", "Verde Viridiana");
        m08.setCategoriaArte(catAcuarela); m08.setProveedorArte(provDR);
        m08.setMarcaArte(marcaDR);         m08.setPresentacion(presTubo20);
        m08.setLineaProducto(lineaEst);
        m08.agregarTecnica(tecAcuarela);
        m08.agregarAlmacen(almDepositoSur);
        em.persist(m08);

        MaterialArte m09 = new MaterialArte(
            "Acuarela Violeta Quinacridona DR Estudio",
            "Violeta frio de gran transparencia y resistencia a la luz",
            new BigDecimal("12.50"), 35, "DR-ACU-004", "Violeta Quinacridona");
        m09.setCategoriaArte(catAcuarela); m09.setProveedorArte(provDR);
        m09.setMarcaArte(marcaDR);         m09.setPresentacion(presTubo20);
        m09.setLineaProducto(lineaEst);
        m09.agregarTecnica(tecAcuarela); m09.agregarTecnica(tecMixta);
        m09.agregarAlmacen(almBodegaNorte); m09.agregarAlmacen(almDepositoSur);
        em.persist(m09);

        MaterialArte m10 = new MaterialArte(
            "Acuarela Amarillo Limon DR Escolar",
            "Amarillo claro y limpio, formula simplificada para uso educativo",
            new BigDecimal("5.90"), 90, "DR-ACU-005", "Amarillo Limon");
        m10.setCategoriaArte(catAcuarela); m10.setProveedorArte(provDR);
        m10.setMarcaArte(marcaDR);         m10.setPresentacion(presTubo20);
        m10.setLineaProducto(lineaEsc);
        m10.agregarTecnica(tecAcuarela);
        m10.agregarAlmacen(almTiendaCentro); m10.agregarAlmacen(almDepositoSur);
        em.persist(m10);

        // -- Lápices y Grafito --------------------
        MaterialArte m11 = new MaterialArte(
            "Lapiz de Grafito HB FC Escolar",
            "Dureza media, trazo equilibrado, ideal para escritura y bocetos",
            new BigDecimal("6.40"), 200, "FC-GRA-001", "Grafito HB");
        m11.setCategoriaArte(catLapices); m11.setProveedorArte(provFC);
        m11.setMarcaArte(marcaFC);        m11.setPresentacion(presSet24);
        m11.setLineaProducto(lineaEsc);
        m11.agregarTecnica(tecDibujo);
        m11.agregarAlmacen(almBodegaNorte); m11.agregarAlmacen(almTiendaCentro);
        em.persist(m11);

        MaterialArte m12 = new MaterialArte(
            "Lapiz de Grafito 2B FC Estudio",
            "Dureza suave, trazo oscuro y fluido para bocetos artisticos",
            new BigDecimal("6.40"), 150, "FC-GRA-002", "Grafito 2B");
        m12.setCategoriaArte(catLapices); m12.setProveedorArte(provFC);
        m12.setMarcaArte(marcaFC);        m12.setPresentacion(presSet24);
        m12.setLineaProducto(lineaEst);
        m12.agregarTecnica(tecDibujo);
        m12.agregarAlmacen(almBodegaNorte); m12.agregarAlmacen(almTiendaCentro);
        em.persist(m12);

        MaterialArte m13 = new MaterialArte(
            "Lapiz de Grafito 6B FC Profesional",
            "Trazo muy oscuro y suave para sombreados profundos y dibujo artistico",
            new BigDecimal("9.20"), 75, "FC-GRA-003", "Grafito 6B");
        m13.setCategoriaArte(catLapices); m13.setProveedorArte(provFC);
        m13.setMarcaArte(marcaFC);        m13.setPresentacion(presSet12);
        m13.setLineaProducto(lineaPro);
        m13.agregarTecnica(tecDibujo); m13.agregarTecnica(tecPastel);
        m13.agregarAlmacen(almTiendaCentro); m13.agregarAlmacen(almDepositoSur);
        em.persist(m13);

        MaterialArte m14 = new MaterialArte(
            "Lapiz de Color Rojo Cereza PS Premier",
            "Alta pigmentacion, nucleo grueso 3.8mm, capas uniformes",
            new BigDecimal("16.90"), 45, "PS-COL-001", "Rojo Cereza");
        m14.setCategoriaArte(catLapices); m14.setProveedorArte(provFC);
        m14.setMarcaArte(marcaPS);        m14.setPresentacion(presSet12);
        m14.setLineaProducto(lineaPro);
        m14.agregarTecnica(tecDibujo); m14.agregarTecnica(tecPastel);
        m14.agregarAlmacen(almBodegaNorte); m14.agregarAlmacen(almTiendaCentro);
        em.persist(m14);

        MaterialArte m15 = new MaterialArte(
            "Lapiz de Color Azul Marino PS Premier",
            "Azul oscuro intenso, excelente para ilustracion y retrato",
            new BigDecimal("16.90"), 42, "PS-COL-002", "Azul Marino");
        m15.setCategoriaArte(catLapices); m15.setProveedorArte(provFC);
        m15.setMarcaArte(marcaPS);        m15.setPresentacion(presSet12);
        m15.setLineaProducto(lineaPro);
        m15.agregarTecnica(tecDibujo); m15.agregarTecnica(tecPastel);
        m15.agregarAlmacen(almBodegaNorte);
        em.persist(m15);

        MaterialArte m16 = new MaterialArte(
            "Carboncillo Suave 6mm FC",
            "Carbon de sauce comprimido, trazo oscuro y difuminable",
            new BigDecimal("7.50"), 25, "FC-CAR-001", "Negro Carbon");
        m16.setCategoriaArte(catLapices); m16.setProveedorArte(provFC);
        m16.setMarcaArte(marcaFC);        m16.setPresentacion(presSet24);
        m16.setLineaProducto(lineaEst);
        m16.agregarTecnica(tecPastel); m16.agregarTecnica(tecDibujo);
        m16.agregarAlmacen(almTiendaCentro); m16.agregarAlmacen(almDepositoSur);
        em.persist(m16);

        MaterialArte m17 = new MaterialArte(
            "Pastel al Oleo Azul Cobalto PS",
            "Barra de pastel grasa, colores intensos y cremosos",
            new BigDecimal("13.20"), 18, "PS-PAS-001", "Azul Cobalto");
        m17.setCategoriaArte(catLapices); m17.setProveedorArte(provFC);
        m17.setMarcaArte(marcaPS);        m17.setPresentacion(presSet12);
        m17.setLineaProducto(lineaEst);
        m17.agregarTecnica(tecPastel); m17.agregarTecnica(tecMixta);
        m17.agregarAlmacen(almDepositoSur);
        em.persist(m17);

        // -- Pinceles Artísticos ---------------------------------
        MaterialArte m18 = new MaterialArte(
            "Pincel Redondo Num.6 DR Kolinsky",
            "Pelo de marta kolinsky, punta perfecta, retencion de agua excepcional",
            new BigDecimal("28.00"), 12, "DR-PIN-001", "N/A");
        m18.setCategoriaArte(catPinceles); m18.setProveedorArte(provDR);
        m18.setMarcaArte(marcaDR);         m18.setPresentacion(presPliego);
        m18.setLineaProducto(lineaPro);
        m18.agregarTecnica(tecAcuarela); m18.agregarTecnica(tecOleo);
        m18.agregarAlmacen(almTiendaCentro);
        em.persist(m18);

        MaterialArte m19 = new MaterialArte(
            "Pincel Plano Num.12 DR Nylon",
            "Fibra sintetica de alto rendimiento, uso para acrilico y oleo",
            new BigDecimal("15.50"), 22, "DR-PIN-002", "N/A");
        m19.setCategoriaArte(catPinceles); m19.setProveedorArte(provDR);
        m19.setMarcaArte(marcaDR);         m19.setPresentacion(presPliego);
        m19.setLineaProducto(lineaEst);
        m19.agregarTecnica(tecOleo); m19.agregarTecnica(tecMixta);
        m19.agregarAlmacen(almTiendaCentro); m19.agregarAlmacen(almDepositoSur);
        em.persist(m19);

        MaterialArte m20 = new MaterialArte(
            "Pincel Abanico Suave WN Hake",
            "Pelo de cabra, ideal para fondos difuminados y cielos en acuarela",
            new BigDecimal("21.30"), 8, "WN-PIN-001", "N/A");
        m20.setCategoriaArte(catPinceles); m20.setProveedorArte(provWN);
        m20.setMarcaArte(marcaWN);         m20.setPresentacion(presPliego);
        m20.setLineaProducto(lineaPro);
        m20.agregarTecnica(tecAcuarela); m20.agregarTecnica(tecOleo);
        m20.agregarAlmacen(almTiendaCentro);
        em.persist(m20);

        // -- Papeles y Soportes -----------------------------------
        MaterialArte m21 = new MaterialArte(
            "Papel Acuarela 300g A4 FC Cold Press",
            "100% algodon, grano fino, 300 g/m², formato A4",
            new BigDecimal("12.00"), 95, "FC-PAP-001", "Blanco Natural");
        m21.setCategoriaArte(catSoportes); m21.setProveedorArte(provFC);
        m21.setMarcaArte(marcaFC);         m21.setPresentacion(presPliego);
        m21.setLineaProducto(lineaPro);
        m21.agregarTecnica(tecAcuarela); m21.agregarTecnica(tecMixta);
        m21.agregarAlmacen(almBodegaNorte); m21.agregarAlmacen(almTiendaCentro);
        em.persist(m21);

        MaterialArte m22 = new MaterialArte(
            "Lienzo Estirado 40x50cm DR",
            "Lienzo de algodon 380 g/m² sobre bastidor de pino, imprimado",
            new BigDecimal("9.80"), 37, "DR-LIE-001", "Blanco Imprimado");
        m22.setCategoriaArte(catSoportes); m22.setProveedorArte(provDR);
        m22.setMarcaArte(marcaDR);         m22.setPresentacion(presPliego);
        m22.setLineaProducto(lineaEst);
        m22.agregarTecnica(tecOleo); m22.agregarTecnica(tecMixta);
        m22.agregarAlmacen(almDepositoSur); m22.agregarAlmacen(almBodegaNorte);
        em.persist(m22);

        MaterialArte m23 = new MaterialArte(
            "Barniz Final Satinado WN",
            "Barniz removible para oleo y acrilico, acabado satinado duradero",
            new BigDecimal("24.50"), 10, "WN-BAR-001", "Transparente");
        m23.setCategoriaArte(catSoportes); m23.setProveedorArte(provWN);
        m23.setMarcaArte(marcaWN);         m23.setPresentacion(presFrasco);
        m23.setLineaProducto(lineaPro);
        m23.agregarTecnica(tecOleo); m23.agregarTecnica(tecMixta);
        m23.agregarAlmacen(almBodegaNorte); m23.agregarAlmacen(almTiendaCentro);
        em.persist(m23);

        em.getTransaction().commit();
        System.out.println("\n [OK] Datos persistidos correctamente en la base de datos.\n");
    }

    // ============================================================
    //  CONSULTAS JPQL
    // ============================================================
    private static void ejecutarConsultas(MaterialArteDao dao) {

        separador("CONSULTA 1 - Materiales de Winsor & Newton en Pinturas al Oleo");
        System.out.println("JPQL: Involucra MaterialArte + ProveedorArte + CategoriaArte");
        System.out.println("Filtro: proveedor = 'Winsor & Newton Latinoamerica S.A.' " +
                           "AND categoria = 'Pinturas al Oleo'");
        System.out.println("Orden: precio ASC\n");

        List<MaterialArte> r1 = dao.consulta1_MaterialesPorProveedorYCategoria(
            "Winsor & Newton Latinoamerica S.A.", "Pinturas al oleo");

        if (r1.isEmpty()) {
            System.out.println("  (Sin resultados)");
        } else {
            r1.forEach(m -> System.out.printf("  %-45s | $%-8.2f | Inv: %d%n",
                m.getNombreMaterial(), m.getPrecioMaterial(), m.getInventarioMaterial()));
        }

        separador("CONSULTA 2 -- Bajo inventario (<50) en categoria 'Acuarelas'");
        System.out.println("JPQL: Involucra MaterialArte + CategoriaArte + Almacen (JOIN M:M)");
        System.out.println("Filtro: inventario_material < 50 AND id_categoria = 2");
        System.out.println("Orden: inventario ASC (mas critico primero)\n");

        List<MaterialArte> r2 = dao.consulta2_BajoInventarioPorCategoriaYAlmacen(50, 2L);

        if (r2.isEmpty()) {
            System.out.println("  (Sin resultados)");
        } else {
            r2.forEach(m -> System.out.printf("  %-45s | Inv: %-4d | $%.2f%n",
                m.getNombreMaterial(), m.getInventarioMaterial(), m.getPrecioMaterial()));
        }

        separador("CONSULTA 3 -- Promedio de precio por marca (promedio > $12), pag. 0, tam. 10");
        System.out.println("JPQL: Involucra MaterialArte + MarcaArte");
        System.out.println("Agregacion: GROUP BY marca, HAVING AVG(precio) > 12");
        System.out.println("Orden: promedio DESC | Paginacion: pagina 0, 10 registros\n");

        List<Object[]> r3 = dao.consulta3_PromedioPrecioPorMarca(
            new BigDecimal("12.00"), 0, 10);

        if (r3.isEmpty()) {
            System.out.println("  (Sin resultados)");
        } else {
            System.out.printf("  %-25s | %-14s | %s%n", "Marca", "Precio Promedio", "# Materiales");
            System.out.println("  " + "-".repeat(55));
            r3.forEach(row -> System.out.printf("  %-25s | $%-13.2f | %d%n",
                row[0], row[1], row[2]));
        }

        separador("CONSULTA 4 -- Materiales de 'Acuarela' en 'Linea Profesional', pag. 0, tam. 5");
        System.out.println("JPQL: Involucra MaterialArte + TecnicaArtistica (M:M) + LineaProducto");
        System.out.println("Filtro: tecnica = 'Acuarela' AND linea = 'Linea Profesional'");
        System.out.println("Orden: precio DESC | Paginacion: pagina 0, 5 registros\n");

        List<MaterialArte> r4 = dao.consulta4_MaterialesPorTecnicaYLinea(
            "Acuarela", "Línea Profesional", 0, 5);

        if (r4.isEmpty()) {
            System.out.println("  (Sin resultados)");
        } else {
            r4.forEach(m -> System.out.printf("  %-45s | $%-8.2f | Linea: %s%n",
                m.getNombreMaterial(), m.getPrecioMaterial(),
                m.getLineaProducto().getNombreLinea()));
        }

        System.out.println("\n" + "=".repeat(70));
        System.out.println("  [FIN] Consultas JPQL ejecutadas correctamente.");
        System.out.println("=".repeat(70) + "\n");
    }

    private static void separador(String titulo) {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("  " + titulo);
        System.out.println("=".repeat(70));
    }
}