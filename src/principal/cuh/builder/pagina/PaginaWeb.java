package cuh.builder.pagina;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * PRODUCTO del Caso 3: el resultado de construir una página.
 *
 * <p>Según el constructor concreto utilizado, el contenido será HTML o un
 * esquema de texto; por eso guarda el {@link FormatoPagina}. Es inmutable.</p>
 */
public final class PaginaWeb {

    /** Título de la página. */
    private final String titulo;

    /** Formato en que se generó el contenido. */
    private final FormatoPagina formato;

    /** Contenido completo ya generado (código HTML o texto plano). */
    private final String contenido;

    /**
     * @param titulo    título de la página
     * @param formato   formato del contenido
     * @param contenido contenido completo generado por un constructor
     */
    public PaginaWeb(String titulo, FormatoPagina formato, String contenido) {
        this.titulo = titulo;
        this.formato = formato;
        this.contenido = contenido;
    }

    /** @return título de la página */
    public String getTitulo() {
        return titulo;
    }

    /** @return formato del contenido */
    public FormatoPagina getFormato() {
        return formato;
    }

    /** @return contenido generado (HTML o texto) */
    public String getContenido() {
        return contenido;
    }

    /**
     * Guarda el contenido en un archivo con codificación UTF-8, creando las
     * carpetas intermedias si no existen.
     *
     * @param archivo ruta del archivo destino
     * @throws IOException si no se puede escribir el archivo
     */
    public void guardarEn(Path archivo) throws IOException {
        Path carpeta = archivo.toAbsolutePath().getParent();
        if (carpeta != null) {
            Files.createDirectories(carpeta);
        }
        Files.writeString(archivo, contenido, StandardCharsets.UTF_8);
    }
}
