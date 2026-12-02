package cuh.builder.pruebas;

import cuh.builder.pagina.BotonPagina;
import cuh.builder.pagina.ConstructorPagina;
import cuh.builder.pagina.ConstructorPaginaHtml;
import cuh.builder.pagina.ConstructorPaginaTexto;
import cuh.builder.pagina.DirectorPaginaCuh;
import cuh.builder.pagina.FormatoPagina;
import cuh.builder.pagina.PaginaWeb;
import cuh.builder.pagina.PaletaColores;
import cuh.builder.pagina.SeccionPagina;
import cuh.builder.programa.NivelAcademico;
import cuh.builder.programa.ProgramaAcademico;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static cuh.builder.pruebas.MiniPruebas.afirmarIgual;
import static cuh.builder.pruebas.MiniPruebas.afirmarLanza;
import static cuh.builder.pruebas.MiniPruebas.afirmarVerdadero;

/**
 * Pruebas del Caso 3: Builder GoF que produce páginas HTML y esquemas de texto.
 */
final class PruebasPaginaWeb {

    private PruebasPaginaWeb() {
    }

    /** Oferta mínima de ejemplo para alimentar la página de inicio. */
    private static List<ProgramaAcademico> ofertaDePrueba() {
        return List.of(
                ProgramaAcademico.constructor().nombre("Ingeniería en Sistemas")
                        .nivel(NivelAcademico.INGENIERIA).duracionSemestres(9).creditos(320)
                        .agregarMateriaClave("Sistemas Operativos").construir(),
                ProgramaAcademico.constructor().nombre("Maestría en Computación")
                        .nivel(NivelAcademico.MAESTRIA).duracionSemestres(4).creditos(90)
                        .agregarMateriaClave("Inteligencia Artificial").construir());
    }

    /** Ejecuta todas las pruebas del Caso 3. */
    static void ejecutar(MiniPruebas pruebas) {
        pruebas.grupo("Caso 3 · PaginaWeb CUH (Builder GoF)");

        DirectorPaginaCuh director = new DirectorPaginaCuh();

        pruebas.probar("La página de inicio HTML incluye título, botones, secciones y paleta CUH", () -> {
            ConstructorPaginaHtml constructor = new ConstructorPaginaHtml();
            director.construirPaginaInicio(constructor, ofertaDePrueba());
            PaginaWeb pagina = constructor.obtenerResultado();
            String html = pagina.getContenido();
            afirmarIgual(FormatoPagina.HTML, pagina.getFormato(), "formato");
            afirmarVerdadero(html.contains("<title>Universidad CUH</title>"), "título");
            afirmarVerdadero(html.contains("class=\"boton destacado\" href=\"chico_chica_cuh.html\""), "botón destacado");
            afirmarVerdadero(html.contains("id=\"oferta-ingenieria\""), "sección de ingenierías");
            afirmarVerdadero(html.contains("id=\"oferta-maestria\""), "sección de maestrías");
            afirmarVerdadero(!html.contains("id=\"oferta-doctorado\""), "no hay sección sin programas");
            afirmarVerdadero(html.contains(PaletaColores.paletaCuh().fondo()), "color de fondo crema");
        });

        pruebas.probar("La misma receta produce un esquema de texto con el constructor de texto", () -> {
            ConstructorPaginaTexto constructor = new ConstructorPaginaTexto();
            director.construirPaginaInicio(constructor, ofertaDePrueba());
            PaginaWeb pagina = constructor.obtenerResultado();
            afirmarIgual(FormatoPagina.TEXTO, pagina.getFormato(), "formato");
            afirmarVerdadero(pagina.getContenido().contains("=== Universidad CUH ==="), "título del esquema");
            afirmarVerdadero(pagina.getContenido().contains("SECCIÓN (#oferta-ingenieria)"), "sección en el esquema");
        });

        pruebas.probar("La página Chico y Chica CUH tiene exactamente 15 candidatos", () -> {
            ConstructorPaginaTexto constructor = new ConstructorPaginaTexto();
            director.construirPaginaChicoChicaCuh(constructor);
            String texto = constructor.obtenerResultado().getContenido();
            afirmarVerdadero(texto.contains("Candidato 01"), "primer candidato");
            afirmarVerdadero(texto.contains("Candidato 15"), "candidato número 15");
            afirmarVerdadero(!texto.contains("Candidato 16"), "no debe existir el candidato 16");
        });

        pruebas.probar("El HTML escapa el texto para evitar inyección de código", () -> {
            ConstructorPaginaHtml constructor = new ConstructorPaginaHtml();
            // Se intenta colar una etiqueta <script> a través del título de una sección.
            constructor.definirTitulo("Prueba");
            constructor.agregarSeccion(new SeccionPagina("peligro", "<script>alert(1)</script>",
                    List.of("Texto con \"comillas\" & <etiquetas>")));
            String html = constructor.obtenerResultado().getContenido();
            afirmarVerdadero(!html.contains("<script>"), "no debe quedar ninguna etiqueta script");
            afirmarVerdadero(html.contains("&lt;script&gt;"), "el texto se muestra escapado");
            afirmarVerdadero(html.contains("&amp;"), "el ampersand se escapa");
        });

        pruebas.probar("Un botón rechaza destinos peligrosos como javascript:", () -> {
            afirmarLanza(IllegalArgumentException.class,
                    () -> new BotonPagina("Malo", "javascript:alert(1)", false), "destino peligroso");
            afirmarLanza(IllegalArgumentException.class,
                    () -> new BotonPagina("", "#x", false), "texto vacío");
        });

        pruebas.probar("La paleta y la sección validan sus datos", () -> {
            afirmarLanza(IllegalArgumentException.class,
                    () -> new PaletaColores("rojo", "#000000", "#000000", "#000000", "#000000", "#000000"),
                    "color inválido");
            afirmarLanza(IllegalArgumentException.class,
                    () -> new SeccionPagina("Id Con Espacios", "Título", List.of()), "id inválido");
        });

        pruebas.probar("Obtener el resultado sin título lanza IllegalStateException", () -> {
            ConstructorPagina constructor = new ConstructorPaginaHtml();
            afirmarLanza(IllegalStateException.class, constructor::obtenerResultado, "falta el título");
        });

        pruebas.probar("El constructor se reinicia tras entregar una página", () -> {
            ConstructorPaginaHtml constructor = new ConstructorPaginaHtml();
            director.construirPaginaChicoChicaCuh(constructor);
            constructor.obtenerResultado();
            afirmarLanza(IllegalStateException.class, constructor::obtenerResultado,
                    "tras entregar, el constructor queda vacío y sin título");
        });

        pruebas.probar("guardarEn escribe el archivo en UTF-8 con el mismo contenido", () -> {
            try {
                // Se usa una carpeta temporal para no ensuciar el proyecto.
                Path carpeta = Files.createTempDirectory("prueba-builder");
                Path archivo = carpeta.resolve("subcarpeta").resolve("pagina.html");
                ConstructorPaginaHtml constructor = new ConstructorPaginaHtml();
                director.construirPaginaChicoChicaCuh(constructor);
                PaginaWeb pagina = constructor.obtenerResultado();
                pagina.guardarEn(archivo);
                String leido = Files.readString(archivo, StandardCharsets.UTF_8);
                afirmarIgual(pagina.getContenido(), leido, "contenido guardado");
                // Limpieza de los archivos temporales
                Files.delete(archivo);
                Files.delete(archivo.getParent());
                Files.delete(carpeta);
            } catch (IOException e) {
                throw new AssertionError("Error de E/S: " + e);
            }
        });
    }
}
