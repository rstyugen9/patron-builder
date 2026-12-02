package cuh.builder.programa;

import java.util.List;

/**
 * Excepción que lanza {@link ProgramaAcademico.Constructor#construir()} cuando
 * los datos acumulados no forman un programa válido.
 *
 * <p>En lugar de fallar con el primer problema, el constructor reúne
 * <strong>todos</strong> los errores y los informa juntos, lo que facilita
 * corregir la captura en un solo intento.</p>
 */
public class ProgramaInvalidoException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    /**
     * Lista de mensajes, uno por cada regla de validación incumplida.
     * Se crea con {@code List.copyOf}, que devuelve una lista serializable e
     * inmutable; por eso se silencia el aviso "serial" del compilador.
     */
    @SuppressWarnings("serial")
    private final List<String> errores;

    /**
     * @param errores mensajes de validación (se copia la lista para que sea inmutable)
     */
    public ProgramaInvalidoException(List<String> errores) {
        super("El programa académico no es válido: " + String.join("; ", errores));
        this.errores = List.copyOf(errores);
    }

    /** @return lista inmutable con cada error de validación */
    public List<String> getErrores() {
        return errores;
    }
}
