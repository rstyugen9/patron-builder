package cuh.builder.pagina;

import java.util.regex.Pattern;

/**
 * Paleta de colores de una página web.
 *
 * <p>Es un {@code record} (clase de datos inmutable). Valida en su constructor
 * compacto que cada color sea un código hexadecimal de la forma {@code #RRGGBB};
 * así nunca se puede colar texto arbitrario dentro del CSS generado.</p>
 *
 * @param fondo      color de fondo de la página
 * @param texto      color del texto principal
 * @param primario   color de encabezados y acentos fuertes
 * @param secundario color de los botones
 * @param acento     color de botones destacados y subrayados
 * @param superficie color de las tarjetas
 */
public record PaletaColores(String fondo, String texto, String primario,
                            String secundario, String acento, String superficie) {

    /** Patrón de un color hexadecimal válido, por ejemplo "#9B1B30". */
    private static final Pattern PATRON_HEXADECIMAL = Pattern.compile("^#[0-9A-Fa-f]{6}$");

    /** Constructor compacto: se ejecuta antes de asignar los campos. */
    public PaletaColores {
        validar("fondo", fondo);
        validar("texto", texto);
        validar("primario", primario);
        validar("secundario", secundario);
        validar("acento", acento);
        validar("superficie", superficie);
    }

    /**
     * Paleta oficial de la página CUH: fondo crema y colores cálidos y
     * llamativos, evitando el azul, el morado y el blanco puro.
     *
     * @return la paleta CUH
     */
    public static PaletaColores paletaCuh() {
        return new PaletaColores(
                "#FBF1DC",  // fondo: crema
                "#3B2A20",  // texto: café oscuro
                "#9B1B30",  // primario: granate
                "#E8751A",  // secundario: naranja
                "#F2B705",  // acento: mostaza
                "#F3E2BE"); // superficie: crema más oscuro
    }

    /**
     * Comprueba que un color tenga formato {@code #RRGGBB}.
     *
     * @param nombreCampo nombre del color, para el mensaje de error
     * @param valor       valor a revisar
     * @throws IllegalArgumentException si el valor no es un hexadecimal válido
     */
    private static void validar(String nombreCampo, String valor) {
        if (valor == null || !PATRON_HEXADECIMAL.matcher(valor).matches()) {
            throw new IllegalArgumentException(
                    "El color '" + nombreCampo + "' debe tener formato #RRGGBB, pero era: " + valor);
        }
    }
}
