package cuh.builder.programa;

/**
 * Modalidad en la que se imparte un {@link ProgramaAcademico}.
 */
public enum Modalidad {

    PRESENCIAL("Presencial"),
    EN_LINEA("En línea"),
    MIXTA("Mixta");

    /** Texto legible para mostrar al usuario. */
    private final String etiqueta;

    Modalidad(String etiqueta) {
        this.etiqueta = etiqueta;
    }

    /** @return nombre de la modalidad listo para mostrarse */
    public String getEtiqueta() {
        return etiqueta;
    }
}
