package cuh.builder.pagina;

/**
 * CONSTRUCTOR ABSTRACTO (interfaz Builder) del Caso 3.
 *
 * <p>Define los pasos para construir una página: título, paleta, botones de
 * navegación, secciones y pie de página. Cada constructor concreto decide en
 * qué formato se representa el resultado ({@link ConstructorPaginaHtml} o
 * {@link ConstructorPaginaTexto}).</p>
 *
 * <p>El {@link DirectorPaginaCuh} usa solo esta interfaz, de modo que la
 * <em>misma receta</em> sirve para producir HTML y para producir un esquema.</p>
 */
public interface ConstructorPagina {

    /** Descarta lo acumulado y deja el constructor listo para una página nueva. */
    void reiniciar();

    /** @param titulo título de la página (obligatorio antes de obtener el resultado) */
    void definirTitulo(String titulo);

    /** @param paleta colores que usará la página */
    void definirPaleta(PaletaColores paleta);

    /** @param boton botón de navegación que se agrega al encabezado */
    void agregarBoton(BotonPagina boton);

    /** @param seccion sección que se agrega al cuerpo de la página */
    void agregarSeccion(SeccionPagina seccion);

    /** @param texto texto del pie de página */
    void definirPiePagina(String texto);

    /**
     * Entrega la página terminada y reinicia el constructor.
     *
     * @return la página construida
     * @throws IllegalStateException si falta información obligatoria (el título)
     */
    PaginaWeb obtenerResultado();
}
