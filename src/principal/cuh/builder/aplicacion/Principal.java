package cuh.builder.aplicacion;

import cuh.builder.computadora.Computadora;
import cuh.builder.computadora.ConstructorComputadora;
import cuh.builder.computadora.ConstructorComputadoraGamer;
import cuh.builder.computadora.ConstructorComputadoraOficina;
import cuh.builder.computadora.IngenieroEnsamblador;
import cuh.builder.pagina.ConstructorPaginaHtml;
import cuh.builder.pagina.ConstructorPaginaTexto;
import cuh.builder.pagina.DirectorPaginaCuh;
import cuh.builder.pagina.PaginaWeb;
import cuh.builder.programa.Modalidad;
import cuh.builder.programa.NivelAcademico;
import cuh.builder.programa.ProgramaAcademico;
import cuh.builder.programa.ProgramaInvalidoException;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

/**
 * CLIENTE: programa de demostración que ejecuta los tres casos de uso.
 *
 * <p>Uso: {@code java -cp compilado cuh.builder.aplicacion.Principal [carpetaSalida]}.
 * Los archivos generados (HTML y esquema de texto) se guardan en la carpeta de
 * salida indicada, o en {@code salida/} si no se indica ninguna.</p>
 */
public class Principal {

    /** Punto de entrada del programa. */
    public static void main(String[] args) throws IOException {
        Path carpetaSalida = Path.of(args.length > 0 ? args[0] : "salida");

        demostrarCaso1Computadoras();
        List<ProgramaAcademico> oferta = demostrarCaso2ProgramasAcademicos();
        demostrarCaso3PaginasCuh(oferta, carpetaSalida);
    }

    // ------------------------------------------------------------------
    // CASO 1: Builder clásico (GoF) con Director
    // ------------------------------------------------------------------

    /** Ensambla dos computadoras con el mismo Director y distintos constructores. */
    private static void demostrarCaso1Computadoras() {
        imprimirTitulo("CASO 1 · Builder clásico (GoF): ensamblaje de computadoras");

        IngenieroEnsamblador director = new IngenieroEnsamblador();

        // Mismo Director, distinto constructor => distinta representación del producto.
        ConstructorComputadora constructorGamer = new ConstructorComputadoraGamer();
        director.ensamblarEquipoCompleto(constructorGamer);
        Computadora equipoGamer = constructorGamer.obtenerResultado();

        ConstructorComputadora constructorOficina = new ConstructorComputadoraOficina();
        director.ensamblarEquipoBasico(constructorOficina);
        Computadora equipoOficina = constructorOficina.obtenerResultado();

        System.out.println("Equipo gamer:\n" + equipoGamer + "\n");
        System.out.println("Equipo de oficina:\n" + equipoOficina + "\n");
    }

    // ------------------------------------------------------------------
    // CASO 2: Builder fluido con validación (tema CUH)
    // ------------------------------------------------------------------

    /**
     * Construye la oferta académica de ejemplo y muestra la validación.
     *
     * @return la lista de programas construidos, que se reutiliza en el Caso 3
     */
    private static List<ProgramaAcademico> demostrarCaso2ProgramasAcademicos() {
        imprimirTitulo("CASO 2 · Builder fluido: programas académicos de CUH");

        // Datos de ejemplo (ficticios) para la demostración.
        ProgramaAcademico licenciatura = ProgramaAcademico.constructor()
                .nombre("Licenciatura en Administración")
                .nivel(NivelAcademico.LICENCIATURA)
                .duracionSemestres(8)
                .creditos(300)
                .agregarMateriaClave("Contabilidad")
                .agregarMateriaClave("Mercadotecnia")
                .construir(); // opcionales con valores por defecto

        ProgramaAcademico ingenieria = ProgramaAcademico.constructor()
                .nombre("Ingeniería en Sistemas Computacionales")
                .nivel(NivelAcademico.INGENIERIA)
                .duracionSemestres(9)
                .creditos(320)
                .agregarMateriaClave("Sistemas Operativos")
                .agregarMateriaClave("Patrones de Diseño")
                .agregarMateriaClave("Investigación de Operaciones")
                .becaDisponible(true)
                .descripcion("Formación en software, redes y sistemas.")
                .construir();

        ProgramaAcademico maestria = ProgramaAcademico.constructor()
                .nombre("Maestría en Ciencias de la Computación")
                .nivel(NivelAcademico.MAESTRIA)
                .duracionSemestres(4)
                .creditos(90)
                .agregarMateriaClave("Inteligencia Artificial")
                .modalidad(Modalidad.MIXTA)
                .becaDisponible(true)
                .construir();

        ProgramaAcademico doctorado = ProgramaAcademico.constructor()
                .nombre("Doctorado en Ingeniería")
                .nivel(NivelAcademico.DOCTORADO)
                .duracionSemestres(8)
                .creditos(160)
                .agregarMateriaClave("Metodología de la Investigación")
                .campus("Campus Posgrado")
                .construir();

        List<ProgramaAcademico> oferta = List.of(licenciatura, ingenieria, maestria, doctorado);
        oferta.forEach(programa -> System.out.println("  " + programa));

        // Validación: un Builder incompleto no produce un objeto inválido.
        System.out.println("\nIntento de construir un programa incompleto:");
        try {
            ProgramaAcademico.constructor().nombre("   ").construir();
        } catch (ProgramaInvalidoException e) {
            e.getErrores().forEach(error -> System.out.println("  - " + error));
        }
        System.out.println();
        return oferta;
    }

    // ------------------------------------------------------------------
    // CASO 3: Builder GoF con dos representaciones (tema CUH)
    // ------------------------------------------------------------------

    /**
     * Construye las páginas de CUH en HTML y en esquema de texto.
     *
     * @param oferta        programas académicos que alimentan la página de inicio
     * @param carpetaSalida carpeta donde se guardan los archivos generados
     */
    private static void demostrarCaso3PaginasCuh(List<ProgramaAcademico> oferta, Path carpetaSalida)
            throws IOException {
        imprimirTitulo("CASO 3 · Builder GoF: páginas de la universidad CUH");

        DirectorPaginaCuh director = new DirectorPaginaCuh();
        ConstructorPaginaHtml constructorHtml = new ConstructorPaginaHtml();
        ConstructorPaginaTexto constructorTexto = new ConstructorPaginaTexto();

        // Página de inicio en HTML
        director.construirPaginaInicio(constructorHtml, oferta);
        PaginaWeb inicioHtml = constructorHtml.obtenerResultado();
        inicioHtml.guardarEn(carpetaSalida.resolve("pagina_inicio_cuh.html"));

        // La MISMA receta, pero con el constructor de texto
        director.construirPaginaInicio(constructorTexto, oferta);
        PaginaWeb inicioTexto = constructorTexto.obtenerResultado();
        inicioTexto.guardarEn(carpetaSalida.resolve("esquema_pagina_inicio.txt"));

        // Página "Chico y Chica CUH" en HTML
        director.construirPaginaChicoChicaCuh(constructorHtml);
        PaginaWeb chicoChicaHtml = constructorHtml.obtenerResultado();
        chicoChicaHtml.guardarEn(carpetaSalida.resolve("chico_chica_cuh.html"));

        System.out.println("Esquema de la página de inicio:\n");
        System.out.println(inicioTexto.getContenido());
        System.out.println("Archivos generados en: " + carpetaSalida.toAbsolutePath());
        System.out.println("  - pagina_inicio_cuh.html");
        System.out.println("  - esquema_pagina_inicio.txt");
        System.out.println("  - chico_chica_cuh.html");
    }

    /** Imprime un encabezado visual para separar los casos en la consola. */
    private static void imprimirTitulo(String titulo) {
        System.out.println("============================================================");
        System.out.println(titulo);
        System.out.println("============================================================");
    }
}
