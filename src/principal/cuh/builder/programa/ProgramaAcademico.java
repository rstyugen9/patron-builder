package cuh.builder.programa;

import java.util.ArrayList;
import java.util.List;

/**
 * PRODUCTO del Caso 2 (Builder fluido, estilo "Effective Java"): un programa
 * académico de la universidad CUH (licenciatura, ingeniería, maestría o
 * doctorado).
 *
 * <p>Tiene varios campos obligatorios y varios opcionales con valores por
 * defecto; justo el escenario donde un constructor con 9 parámetros sería
 * ilegible y propenso a errores. El Builder lo resuelve así:</p>
 *
 * <pre>{@code
 * ProgramaAcademico programa = ProgramaAcademico.constructor()
 *         .nombre("Ingeniería en Sistemas Computacionales")
 *         .nivel(NivelAcademico.INGENIERIA)
 *         .duracionSemestres(9)
 *         .creditos(320)
 *         .agregarMateriaClave("Sistemas Operativos")
 *         .construir();
 * }</pre>
 *
 * <p>La clase es <strong>inmutable</strong>: una vez construida no puede
 * cambiar, por lo que es segura de compartir entre hilos y secciones de la
 * página web.</p>
 */
public final class ProgramaAcademico {

    // ---- Campos obligatorios ----
    private final String nombre;
    private final NivelAcademico nivel;
    private final int duracionSemestres;
    private final int creditos;
    private final List<String> materiasClave;

    // ---- Campos opcionales (tienen valor por defecto) ----
    private final Modalidad modalidad;
    private final String campus;
    private final boolean becaDisponible;
    private final String descripcion;

    /**
     * Constructor privado: la única forma de obtener un programa es mediante
     * {@link Constructor#construir()}, que garantiza datos válidos.
     *
     * @param c constructor con los datos ya validados
     */
    private ProgramaAcademico(Constructor c) {
        this.nombre = c.nombre.trim();
        this.nivel = c.nivel;
        this.duracionSemestres = c.duracionSemestres;
        this.creditos = c.creditos;
        // Copia defensiva e inmutable: si el constructor se sigue usando después,
        // este programa no se ve afectado.
        this.materiasClave = List.copyOf(c.materiasClave);
        this.modalidad = c.modalidad;
        this.campus = c.campus;
        this.becaDisponible = c.becaDisponible;
        this.descripcion = c.descripcion;
    }

    /**
     * Punto de entrada del patrón: crea un constructor nuevo y vacío.
     *
     * @return un {@link Constructor} listo para encadenar llamadas
     */
    public static Constructor constructor() {
        return new Constructor();
    }

    // ------------------------------------------------------------------
    // Consultas (solo lectura)
    // ------------------------------------------------------------------

    /** @return nombre oficial del programa */
    public String getNombre() {
        return nombre;
    }

    /** @return nivel académico */
    public NivelAcademico getNivel() {
        return nivel;
    }

    /** @return duración en semestres */
    public int getDuracionSemestres() {
        return duracionSemestres;
    }

    /** @return total de créditos del plan de estudios */
    public int getCreditos() {
        return creditos;
    }

    /** @return lista inmutable de materias clave */
    public List<String> getMateriasClave() {
        return materiasClave;
    }

    /** @return modalidad de impartición */
    public Modalidad getModalidad() {
        return modalidad;
    }

    /** @return campus donde se imparte */
    public String getCampus() {
        return campus;
    }

    /** @return {@code true} si el programa ofrece beca */
    public boolean isBecaDisponible() {
        return becaDisponible;
    }

    /** @return descripción libre (puede estar vacía) */
    public String getDescripcion() {
        return descripcion;
    }

    /**
     * Resumen de una línea, pensado para mostrarse en una tarjeta de la
     * página web de CUH.
     *
     * @return texto como "Maestría en X · 4 semestres · Mixta · Con beca"
     */
    public String resumen() {
        return nombre + " · " + duracionSemestres + " semestres · "
                + modalidad.getEtiqueta() + " · " + campus
                + (becaDisponible ? " · Con beca" : "");
    }

    @Override
    public String toString() {
        return nivel.getEtiqueta() + ": " + resumen()
                + " [" + creditos + " créditos; materias clave: "
                + String.join(", ", materiasClave) + "]";
    }

    // ==================================================================
    // CONSTRUCTOR (Builder) como clase anidada estática
    // ==================================================================

    /**
     * Constructor fluido de {@link ProgramaAcademico}.
     *
     * <p>Cada método de configuración devuelve {@code this} para permitir el
     * encadenamiento. Al final, {@link #construir()} valida todo y entrega
     * el objeto inmutable.</p>
     */
    public static final class Constructor {

        // Obligatorios (sin valor inicial útil)
        private String nombre;
        private NivelAcademico nivel;
        private int duracionSemestres;
        private int creditos;
        private final List<String> materiasClave = new ArrayList<>();

        // Opcionales con valores por defecto
        private Modalidad modalidad = Modalidad.PRESENCIAL;
        private String campus = "Campus Central";
        private boolean becaDisponible = false;
        private String descripcion = "";

        /** Visibilidad de paquete: se obtiene con {@link ProgramaAcademico#constructor()}. */
        Constructor() {
        }

        /** @param nombre nombre oficial del programa (obligatorio) */
        public Constructor nombre(String nombre) {
            this.nombre = nombre;
            return this;
        }

        /** @param nivel nivel académico (obligatorio) */
        public Constructor nivel(NivelAcademico nivel) {
            this.nivel = nivel;
            return this;
        }

        /** @param duracionSemestres duración entre 1 y 12 semestres (obligatorio) */
        public Constructor duracionSemestres(int duracionSemestres) {
            this.duracionSemestres = duracionSemestres;
            return this;
        }

        /** @param creditos total de créditos, mayor que cero (obligatorio) */
        public Constructor creditos(int creditos) {
            this.creditos = creditos;
            return this;
        }

        /**
         * Agrega una materia clave; se puede llamar varias veces.
         *
         * @param materia nombre de la materia (se ignoran textos vacíos)
         */
        public Constructor agregarMateriaClave(String materia) {
            if (materia != null && !materia.isBlank()) {
                this.materiasClave.add(materia.trim());
            }
            return this;
        }

        /** @param modalidad modalidad de impartición (opcional, por defecto presencial) */
        public Constructor modalidad(Modalidad modalidad) {
            this.modalidad = modalidad;
            return this;
        }

        /** @param campus campus donde se imparte (opcional, por defecto "Campus Central") */
        public Constructor campus(String campus) {
            this.campus = campus;
            return this;
        }

        /** @param becaDisponible indica si hay beca (opcional, por defecto {@code false}) */
        public Constructor becaDisponible(boolean becaDisponible) {
            this.becaDisponible = becaDisponible;
            return this;
        }

        /** @param descripcion texto libre (opcional) */
        public Constructor descripcion(String descripcion) {
            this.descripcion = descripcion == null ? "" : descripcion;
            return this;
        }

        /**
         * Valida los datos acumulados y construye el programa.
         *
         * @return un {@link ProgramaAcademico} inmutable y válido
         * @throws ProgramaInvalidoException si alguna regla de validación falla
         *         (la excepción informa todos los errores a la vez)
         */
        public ProgramaAcademico construir() {
            List<String> errores = validar();
            if (!errores.isEmpty()) {
                throw new ProgramaInvalidoException(errores);
            }
            return new ProgramaAcademico(this);
        }

        /**
         * Revisa todas las reglas de negocio sin detenerse en la primera falla.
         *
         * @return lista de mensajes de error (vacía si todo es válido)
         */
        private List<String> validar() {
            List<String> errores = new ArrayList<>();
            if (nombre == null || nombre.isBlank()) {
                errores.add("el nombre es obligatorio");
            }
            if (nivel == null) {
                errores.add("el nivel académico es obligatorio");
            }
            if (duracionSemestres < 1 || duracionSemestres > 12) {
                errores.add("la duración debe estar entre 1 y 12 semestres");
            }
            if (creditos <= 0) {
                errores.add("los créditos deben ser mayores que cero");
            }
            if (materiasClave.isEmpty()) {
                errores.add("se requiere al menos una materia clave");
            }
            if (modalidad == null) {
                errores.add("la modalidad no puede ser nula");
            }
            if (campus == null || campus.isBlank()) {
                errores.add("el campus no puede estar vacío");
            }
            return errores;
        }
    }
}
