package cuh.builder.programa;

/**
 * Niveles académicos que ofrece la universidad CUH.
 *
 * <p>Se usa como valor obligatorio de un {@link ProgramaAcademico} y también
 * para agrupar la oferta educativa en la página web (Caso 3).</p>
 */
public enum NivelAcademico {

    LICENCIATURA("Licenciatura", "Licenciaturas"),
    INGENIERIA("Ingeniería", "Ingenierías"),
    MAESTRIA("Maestría", "Maestrías"),
    DOCTORADO("Doctorado", "Doctorados");

    /** Nombre en singular, para mostrar en una ficha. */
    private final String etiqueta;

    /** Nombre en plural, para usar como título de sección. */
    private final String etiquetaPlural;

    NivelAcademico(String etiqueta, String etiquetaPlural) {
        this.etiqueta = etiqueta;
        this.etiquetaPlural = etiquetaPlural;
    }

    /** @return nombre del nivel en singular */
    public String getEtiqueta() {
        return etiqueta;
    }

    /** @return nombre del nivel en plural */
    public String getEtiquetaPlural() {
        return etiquetaPlural;
    }
}
