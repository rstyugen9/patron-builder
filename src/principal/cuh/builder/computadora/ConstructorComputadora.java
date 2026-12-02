package cuh.builder.computadora;

/**
 * CONSTRUCTOR ABSTRACTO (interfaz Builder) del Caso 1.
 *
 * <p>Declara los pasos necesarios para ensamblar una {@link Computadora}.
 * No dice <em>cómo</em> se hace cada paso: eso lo deciden los constructores
 * concretos ({@link ConstructorComputadoraGamer},
 * {@link ConstructorComputadoraOficina}).</p>
 *
 * <p>El {@link IngenieroEnsamblador} (Director) solo conoce esta interfaz, por
 * lo que puede ensamblar cualquier tipo de computadora sin cambios.</p>
 */
public interface ConstructorComputadora {

    /** Prepara una computadora nueva y vacía para empezar un ensamblaje. */
    void reiniciar();

    /** Paso 1: elige e instala el procesador. */
    void construirProcesador();

    /** Paso 2: elige e instala la memoria RAM. */
    void construirMemoria();

    /** Paso 3: elige e instala el almacenamiento. */
    void construirAlmacenamiento();

    /** Paso 4 (opcional): instala una tarjeta gráfica dedicada. */
    void construirTarjetaGrafica();

    /** Paso 5: instala el sistema operativo. */
    void instalarSistemaOperativo();

    /**
     * Entrega el producto terminado y deja al constructor listo para
     * ensamblar otra computadora.
     *
     * @return la computadora ensamblada
     */
    Computadora obtenerResultado();
}
