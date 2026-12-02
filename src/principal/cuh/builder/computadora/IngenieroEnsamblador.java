package cuh.builder.computadora;

/**
 * DIRECTOR del Caso 1.
 *
 * <p>Conoce el <strong>orden</strong> y las <strong>recetas</strong> de
 * ensamblaje, pero no sabe qué componentes concretos se instalan: eso lo
 * decide el {@link ConstructorComputadora} que reciba como parámetro.</p>
 *
 * <p>Ventaja: si mañana se agrega un constructor para "estación de trabajo",
 * este Director funciona sin modificarse.</p>
 */
public class IngenieroEnsamblador {

    /**
     * Receta básica: sin tarjeta gráfica dedicada.
     *
     * @param constructor constructor concreto que realizará los pasos
     */
    public void ensamblarEquipoBasico(ConstructorComputadora constructor) {
        constructor.reiniciar();
        constructor.construirProcesador();
        constructor.construirMemoria();
        constructor.construirAlmacenamiento();
        constructor.instalarSistemaOperativo();
    }

    /**
     * Receta completa: incluye tarjeta gráfica dedicada.
     *
     * @param constructor constructor concreto que realizará los pasos
     */
    public void ensamblarEquipoCompleto(ConstructorComputadora constructor) {
        constructor.reiniciar();
        constructor.construirProcesador();
        constructor.construirMemoria();
        constructor.construirAlmacenamiento();
        constructor.construirTarjetaGrafica();
        constructor.instalarSistemaOperativo();
    }
}
