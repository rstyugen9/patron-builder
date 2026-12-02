package cuh.builder.computadora;

/**
 * PRODUCTO del Caso 1 (patrón Builder clásico, versión GoF).
 *
 * <p>Representa una computadora ensamblada. Es el objeto "complejo" que el
 * patrón Builder construye paso a paso.</p>
 *
 * <p>Decisión de diseño: el constructor y los métodos "establecer..." tienen
 * visibilidad de paquete (sin modificador). Así, únicamente las clases del
 * paquete {@code cuh.builder.computadora} (los constructores concretos) pueden
 * modificar la computadora; el código cliente solo puede consultarla.</p>
 */
public class Computadora {

    /** Modelo del procesador, por ejemplo "Intel Core i5-13400". */
    private String procesador;

    /** Cantidad de memoria RAM en gigabytes. */
    private int memoriaRamGb;

    /** Capacidad de almacenamiento en gigabytes. */
    private int almacenamientoGb;

    /** Tarjeta gráfica; por defecto se asume gráfica integrada. */
    private String tarjetaGrafica = "Integrada";

    /** Sistema operativo instalado. */
    private String sistemaOperativo = "Sin sistema operativo";

    /**
     * Constructor con visibilidad de paquete: el cliente no puede crear una
     * computadora "a mano", debe pedirla a un constructor (Builder).
     */
    Computadora() {
        // Intencionalmente vacío: los valores se asignan paso a paso.
    }

    // ------------------------------------------------------------------
    // Métodos de consulta (públicos): el cliente solo puede leer.
    // ------------------------------------------------------------------

    /** @return modelo del procesador */
    public String getProcesador() {
        return procesador;
    }

    /** @return memoria RAM en GB */
    public int getMemoriaRamGb() {
        return memoriaRamGb;
    }

    /** @return almacenamiento en GB */
    public int getAlmacenamientoGb() {
        return almacenamientoGb;
    }

    /** @return descripción de la tarjeta gráfica */
    public String getTarjetaGrafica() {
        return tarjetaGrafica;
    }

    /** @return sistema operativo instalado */
    public String getSistemaOperativo() {
        return sistemaOperativo;
    }

    // ------------------------------------------------------------------
    // Métodos de modificación (visibilidad de paquete): solo los builders.
    // ------------------------------------------------------------------

    /** @param procesador modelo del procesador a instalar */
    void setProcesador(String procesador) {
        this.procesador = procesador;
    }

    /** @param memoriaRamGb gigabytes de RAM a instalar */
    void setMemoriaRamGb(int memoriaRamGb) {
        this.memoriaRamGb = memoriaRamGb;
    }

    /** @param almacenamientoGb gigabytes de almacenamiento a instalar */
    void setAlmacenamientoGb(int almacenamientoGb) {
        this.almacenamientoGb = almacenamientoGb;
    }

    /** @param tarjetaGrafica tarjeta gráfica dedicada a instalar */
    void setTarjetaGrafica(String tarjetaGrafica) {
        this.tarjetaGrafica = tarjetaGrafica;
    }

    /** @param sistemaOperativo sistema operativo a instalar */
    void setSistemaOperativo(String sistemaOperativo) {
        this.sistemaOperativo = sistemaOperativo;
    }

    /**
     * Devuelve una ficha técnica legible de la computadora.
     *
     * @return texto multilínea con las especificaciones
     */
    @Override
    public String toString() {
        return "Computadora {\n"
                + "  Procesador       : " + procesador + "\n"
                + "  Memoria RAM      : " + memoriaRamGb + " GB\n"
                + "  Almacenamiento   : " + almacenamientoGb + " GB\n"
                + "  Tarjeta gráfica  : " + tarjetaGrafica + "\n"
                + "  Sistema operativo: " + sistemaOperativo + "\n"
                + "}";
    }
}
