package cuh.builder.computadora;

/**
 * CONSTRUCTOR CONCRETO #1 del Caso 1: ensambla una computadora de alto
 * rendimiento para videojuegos.
 *
 * <p>Implementa cada paso de {@link ConstructorComputadora} eligiendo
 * componentes potentes. Mantiene internamente la computadora "en obra".</p>
 */
public final class ConstructorComputadoraGamer implements ConstructorComputadora {

    /** Computadora que se está ensamblando actualmente. */
    private Computadora computadora;

    /** Al crearse, el constructor queda listo para ensamblar. */
    public ConstructorComputadoraGamer() {
        reiniciar();
    }

    @Override
    public void reiniciar() {
        // Se descarta cualquier ensamblaje previo y se empieza con un producto limpio.
        this.computadora = new Computadora();
    }

    @Override
    public void construirProcesador() {
        computadora.setProcesador("Intel Core i9-13900K");
    }

    @Override
    public void construirMemoria() {
        computadora.setMemoriaRamGb(32);
    }

    @Override
    public void construirAlmacenamiento() {
        computadora.setAlmacenamientoGb(2000); // SSD NVMe de 2 TB
    }

    @Override
    public void construirTarjetaGrafica() {
        computadora.setTarjetaGrafica("NVIDIA GeForce RTX 4080");
    }

    @Override
    public void instalarSistemaOperativo() {
        computadora.setSistemaOperativo("Windows 11 Pro");
    }

    @Override
    public Computadora obtenerResultado() {
        Computadora terminada = this.computadora;
        // Se prepara una computadora nueva para que el constructor sea reutilizable
        // y el producto entregado no se modifique por accidente después.
        reiniciar();
        return terminada;
    }
}
