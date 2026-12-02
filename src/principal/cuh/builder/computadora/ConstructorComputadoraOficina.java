package cuh.builder.computadora;

/**
 * CONSTRUCTOR CONCRETO #2 del Caso 1: ensambla una computadora económica
 * para tareas de oficina y estudio.
 *
 * <p>Sigue exactamente los mismos pasos que el constructor gamer, pero con
 * componentes distintos. Esto demuestra la idea central del patrón: el
 * <em>mismo proceso</em> de construcción puede crear <em>representaciones
 * diferentes</em>.</p>
 */
public final class ConstructorComputadoraOficina implements ConstructorComputadora {

    /** Computadora que se está ensamblando actualmente. */
    private Computadora computadora;

    /** Al crearse, el constructor queda listo para ensamblar. */
    public ConstructorComputadoraOficina() {
        reiniciar();
    }

    @Override
    public void reiniciar() {
        this.computadora = new Computadora();
    }

    @Override
    public void construirProcesador() {
        computadora.setProcesador("Intel Core i5-13400");
    }

    @Override
    public void construirMemoria() {
        computadora.setMemoriaRamGb(16);
    }

    @Override
    public void construirAlmacenamiento() {
        computadora.setAlmacenamientoGb(512); // SSD SATA de 512 GB
    }

    @Override
    public void construirTarjetaGrafica() {
        // Una computadora de oficina no necesita gráfica dedicada: se conserva
        // el valor por defecto "Integrada" definido en Computadora.
        computadora.setTarjetaGrafica("Integrada");
    }

    @Override
    public void instalarSistemaOperativo() {
        computadora.setSistemaOperativo("Ubuntu 24.04 LTS");
    }

    @Override
    public Computadora obtenerResultado() {
        Computadora terminada = this.computadora;
        reiniciar();
        return terminada;
    }
}
