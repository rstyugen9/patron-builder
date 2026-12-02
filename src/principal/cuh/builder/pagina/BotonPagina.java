package cuh.builder.pagina;

/**
 * Botón de navegación de una página web.
 *
 * <p>Por seguridad solo acepta destinos "seguros": anclas internas
 * ({@code #seccion}), direcciones {@code http://} o {@code https://} y
 * archivos locales {@code .html}. Esto evita destinos peligrosos como
 * {@code javascript:...}.</p>
 *
 * @param texto    texto visible del botón
 * @param destino  enlace al que lleva el botón
 * @param destacado {@code true} para pintarlo con el color de acento
 */
public record BotonPagina(String texto, String destino, boolean destacado) {

    /** Constructor compacto: valida los datos antes de crear el botón. */
    public BotonPagina {
        if (texto == null || texto.isBlank()) {
            throw new IllegalArgumentException("El texto del botón es obligatorio");
        }
        if (!esDestinoSeguro(destino)) {
            throw new IllegalArgumentException("Destino de botón no permitido: " + destino);
        }
    }

    /**
     * Decide si un destino es aceptable.
     *
     * @param destino enlace a revisar
     * @return {@code true} si es ancla interna, URL http(s) o archivo .html local
     */
    private static boolean esDestinoSeguro(String destino) {
        if (destino == null || destino.isBlank()) {
            return false;
        }
        boolean esAncla = destino.startsWith("#");
        boolean esUrlWeb = destino.startsWith("https://") || destino.startsWith("http://");
        boolean esArchivoLocal = destino.endsWith(".html")
                && !destino.contains(":") && !destino.contains("//");
        return esAncla || esUrlWeb || esArchivoLocal;
    }
}
