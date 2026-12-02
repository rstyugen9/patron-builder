package cuh.builder.pruebas;

/**
 * Punto de entrada de las pruebas: ejecuta los tres grupos y termina con
 * código de salida 0 si todo pasó, o 1 si alguna prueba falló (útil para
 * integración continua).
 */
public final class EjecutorPruebas {

    private EjecutorPruebas() {
    }

    /** Ejecuta todas las pruebas del proyecto. */
    public static void main(String[] args) {
        // Un solo objeto acumula los resultados de los tres grupos de pruebas.
        MiniPruebas pruebas = new MiniPruebas();

        PruebasComputadora.ejecutar(pruebas);
        PruebasProgramaAcademico.ejecutar(pruebas);
        PruebasPaginaWeb.ejecutar(pruebas);

        pruebas.imprimirResumen();
        // Código de salida 0 = éxito, 1 = hubo fallos (lo usan los sistemas de CI).
        System.exit(pruebas.todoCorrecto() ? 0 : 1);
    }
}
