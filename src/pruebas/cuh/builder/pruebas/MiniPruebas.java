package cuh.builder.pruebas;

/**
 * Mini marco de pruebas sin dependencias externas.
 *
 * <p>Se creó para que el proyecto compile y se pruebe con solo el JDK (sin
 * Maven, Gradle ni JUnit). Ofrece lo mínimo necesario: ejecutar casos de
 * prueba con nombre, hacer afirmaciones y mostrar un resumen.</p>
 */
public final class MiniPruebas {

    /** Cantidad de pruebas ejecutadas. */
    private int ejecutadas = 0;

    /** Cantidad de pruebas que fallaron. */
    private int fallidas = 0;

    /**
     * Ejecuta un caso de prueba y registra si pasó o falló.
     *
     * @param nombre descripción del caso, en español
     * @param cuerpo código de la prueba (puede lanzar {@link AssertionError})
     */
    public void probar(String nombre, Runnable cuerpo) {
        ejecutadas++;
        try {
            cuerpo.run();
            System.out.println("  [OK]    " + nombre);
        } catch (AssertionError | RuntimeException e) {
            // Cualquier error inesperado también cuenta como fallo de la prueba.
            fallidas++;
            System.out.println("  [FALLO] " + nombre + " -> " + e);
        }
    }

    /** Imprime el título de un grupo de pruebas. */
    public void grupo(String titulo) {
        System.out.println("\n" + titulo);
    }

    /** Imprime el resumen final con totales. */
    public void imprimirResumen() {
        System.out.println("\n------------------------------------------");
        System.out.println("Pruebas ejecutadas: " + ejecutadas
                + " | correctas: " + (ejecutadas - fallidas)
                + " | fallidas: " + fallidas);
    }

    /** @return {@code true} si ninguna prueba falló */
    public boolean todoCorrecto() {
        return fallidas == 0;
    }

    // ------------------------------------------------------------------
    // Afirmaciones
    // ------------------------------------------------------------------

    /** Falla si la condición no es verdadera. */
    public static void afirmarVerdadero(boolean condicion, String mensaje) {
        if (!condicion) {
            throw new AssertionError(mensaje);
        }
    }

    /** Falla si el valor esperado y el actual no son iguales. */
    public static void afirmarIgual(Object esperado, Object actual, String mensaje) {
        if (esperado == null ? actual != null : !esperado.equals(actual)) {
            throw new AssertionError(mensaje + " (esperado: " + esperado + ", actual: " + actual + ")");
        }
    }

    /**
     * Falla si la acción no lanza una excepción del tipo indicado.
     *
     * @param tipo   tipo de excepción esperada
     * @param accion código que debe lanzarla
     * @param mensaje descripción del fallo
     * @return la excepción lanzada, por si la prueba quiere revisarla
     */
    public static <T extends Throwable> T afirmarLanza(Class<T> tipo, Runnable accion, String mensaje) {
        try {
            accion.run();
        } catch (Throwable lanzada) {
            if (tipo.isInstance(lanzada)) {
                return tipo.cast(lanzada);
            }
            throw new AssertionError(mensaje + " (se lanzó " + lanzada.getClass().getSimpleName()
                    + " en lugar de " + tipo.getSimpleName() + ")");
        }
        throw new AssertionError(mensaje + " (no se lanzó ninguna excepción)");
    }
}
