package cuh.builder.pagina;

import java.util.ArrayList;
import java.util.List;

/**
 * CONSTRUCTOR CONCRETO #1 del Caso 3: genera una página HTML completa con CSS
 * incorporado, lista para abrirse en cualquier navegador.
 *
 * <p>Medidas de seguridad: todo texto que proviene del cliente se escapa con
 * {@link #escapar(String)} para evitar inyección de HTML/JavaScript, y la
 * página generada no contiene scripts.</p>
 */
public final class ConstructorPaginaHtml implements ConstructorPagina {

    /** Plantilla CSS; los marcadores {{...}} se sustituyen con la paleta. */
    private static final String PLANTILLA_CSS = """
            body{margin:0;font-family:Georgia,'Times New Roman',serif;background:{{fondo}};color:{{texto}};line-height:1.5}
            header{background:{{primario}};color:{{fondo}};padding:1.5rem 2rem}
            header h1{margin:0 0 .75rem 0}
            nav{display:flex;flex-wrap:wrap;gap:.5rem}
            .boton{display:inline-block;padding:.55rem 1.1rem;border-radius:8px;background:{{secundario}};color:{{texto}};text-decoration:none;font-weight:bold;border:2px solid {{texto}}}
            .boton.destacado{background:{{acento}}}
            .boton:hover{filter:brightness(.9)}
            main{max-width:1000px;margin:0 auto;padding:1.5rem 2rem}
            section{margin-bottom:2rem}
            section h2{color:{{primario}};border-bottom:3px solid {{acento}};padding-bottom:.25rem}
            .rejilla{display:grid;grid-template-columns:repeat(auto-fit,minmax(220px,1fr));gap:1rem}
            .tarjeta{background:{{superficie}};border-left:6px solid {{primario}};border-radius:8px;padding:1rem}
            footer{background:{{texto}};color:{{fondo}};text-align:center;padding:1rem}
            """;

    // Estado acumulado paso a paso por el Director.
    private String titulo;
    private PaletaColores paleta;
    private final List<BotonPagina> botones = new ArrayList<>();
    private final List<SeccionPagina> secciones = new ArrayList<>();
    private String piePagina;

    /** Al crearse, el constructor queda listo para usarse. */
    public ConstructorPaginaHtml() {
        reiniciar();
    }

    @Override
    public void reiniciar() {
        titulo = null;
        paleta = PaletaColores.paletaCuh(); // paleta por defecto
        botones.clear();
        secciones.clear();
        piePagina = "";
    }

    @Override
    public void definirTitulo(String titulo) {
        this.titulo = titulo;
    }

    @Override
    public void definirPaleta(PaletaColores paleta) {
        this.paleta = paleta;
    }

    @Override
    public void agregarBoton(BotonPagina boton) {
        botones.add(boton);
    }

    @Override
    public void agregarSeccion(SeccionPagina seccion) {
        secciones.add(seccion);
    }

    @Override
    public void definirPiePagina(String texto) {
        this.piePagina = texto == null ? "" : texto;
    }

    @Override
    public PaginaWeb obtenerResultado() {
        if (titulo == null || titulo.isBlank()) {
            throw new IllegalStateException("No se puede construir la página: falta el título");
        }
        PaginaWeb pagina = new PaginaWeb(titulo, FormatoPagina.HTML, generarHtml());
        reiniciar(); // el constructor queda limpio para la siguiente página
        return pagina;
    }

    /**
     * Ensambla el documento HTML completo con los datos acumulados.
     *
     * @return código HTML de la página
     */
    private String generarHtml() {
        StringBuilder html = new StringBuilder();

        // --- Cabecera del documento ---
        html.append("<!DOCTYPE html>\n<html lang=\"es\">\n<head>\n")
            .append("<meta charset=\"UTF-8\">\n")
            .append("<meta name=\"viewport\" content=\"width=device-width, initial-scale=1\">\n")
            .append("<title>").append(escapar(titulo)).append("</title>\n")
            .append("<style>\n").append(generarCss()).append("</style>\n")
            .append("</head>\n<body>\n");

        // --- Encabezado con título y botones de navegación ---
        html.append("<header>\n<h1>").append(escapar(titulo)).append("</h1>\n<nav>\n");
        for (BotonPagina boton : botones) {
            html.append("<a class=\"boton").append(boton.destacado() ? " destacado" : "")
                .append("\" href=\"").append(escapar(boton.destino())).append("\">")
                .append(escapar(boton.texto())).append("</a>\n");
        }
        html.append("</nav>\n</header>\n<main>\n");

        // --- Secciones: cada elemento se muestra como una tarjeta ---
        for (SeccionPagina seccion : secciones) {
            html.append("<section id=\"").append(seccion.id()).append("\">\n")
                .append("<h2>").append(escapar(seccion.titulo())).append("</h2>\n")
                .append("<div class=\"rejilla\">\n");
            for (String elemento : seccion.elementos()) {
                html.append("<article class=\"tarjeta\">").append(escapar(elemento)).append("</article>\n");
            }
            html.append("</div>\n</section>\n");
        }
        html.append("</main>\n");

        // --- Pie de página (solo si se definió) ---
        if (!piePagina.isBlank()) {
            html.append("<footer>").append(escapar(piePagina)).append("</footer>\n");
        }
        html.append("</body>\n</html>\n");
        return html.toString();
    }

    /**
     * Sustituye los marcadores de la plantilla CSS por los colores de la paleta.
     *
     * @return hoja de estilos lista para insertarse en la página
     */
    private String generarCss() {
        return PLANTILLA_CSS
                .replace("{{fondo}}", paleta.fondo())
                .replace("{{texto}}", paleta.texto())
                .replace("{{primario}}", paleta.primario())
                .replace("{{secundario}}", paleta.secundario())
                .replace("{{acento}}", paleta.acento())
                .replace("{{superficie}}", paleta.superficie());
    }

    /**
     * Escapa los caracteres especiales de HTML para que el texto se muestre
     * tal cual y nunca se interprete como código.
     *
     * @param texto texto original
     * @return texto seguro para insertar en HTML
     */
    private static String escapar(String texto) {
        return texto.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;")
                    .replace("'", "&#39;");
    }
}
