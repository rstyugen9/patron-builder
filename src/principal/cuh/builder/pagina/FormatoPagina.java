package cuh.builder.pagina;

/**
 * Formatos de salida que pueden producir los constructores de páginas.
 */
public enum FormatoPagina {

    /** Página web lista para abrirse en un navegador. */
    HTML(".html"),

    /** Esquema en texto plano, útil para revisar la estructura de la página. */
    TEXTO(".txt");

    /** Extensión de archivo recomendada para este formato. */
    private final String extension;

    FormatoPagina(String extension) {
        this.extension = extension;
    }

    /** @return extensión con punto, por ejemplo ".html" */
    public String getExtension() {
        return extension;
    }
}
