package cuh.builder.pagina;

import java.util.List;
import java.util.regex.Pattern;

/**
 * Sección de una página web: un título y una lista de elementos de texto
 * (en HTML se muestran como tarjetas).
 *
 * @param id        identificador de la sección (minúsculas, números y guiones);
 *                  sirve como ancla para los botones de navegación
 * @param titulo    título visible de la sección
 * @param elementos textos que forman el contenido de la sección
 */
public record SeccionPagina(String id, String titulo, List<String> elementos) {

    /** Un identificador válido, por ejemplo "oferta-ingenieria". */
    private static final Pattern PATRON_ID = Pattern.compile("^[a-z0-9-]+$");

    /** Constructor compacto: valida y hace una copia inmutable de los elementos. */
    public SeccionPagina {
        if (id == null || !PATRON_ID.matcher(id).matches()) {
            throw new IllegalArgumentException(
                    "El id de sección solo admite minúsculas, números y guiones: " + id);
        }
        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("El título de la sección es obligatorio");
        }
        elementos = List.copyOf(elementos); // copia defensiva e inmutable
    }
}
