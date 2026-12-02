package cuh.builder.pagina;

import cuh.builder.programa.NivelAcademico;
import cuh.builder.programa.ProgramaAcademico;

import java.util.ArrayList;
import java.util.List;

/**
 * DIRECTOR del Caso 3: conoce las "recetas" de las páginas de la universidad
 * CUH y las construye usando cualquier {@link ConstructorPagina}.
 *
 * <p>Integra los casos anteriores: la página de inicio se alimenta de objetos
 * {@link ProgramaAcademico} (Caso 2), construidos a su vez con su propio Builder.</p>
 */
public class DirectorPaginaCuh {

    /** Cantidad de candidatos del apartado "Chico y Chica CUH". */
    public static final int TOTAL_CANDIDATOS = 15;

    /** Texto del pie de página común a todas las páginas. */
    private static final String PIE_PAGINA =
            "Universidad CUH · Proyecto académico de demostración del patrón Builder";

    /**
     * Receta de la página de inicio: bienvenida y una sección por cada nivel
     * académico que tenga programas en la oferta.
     *
     * @param constructor constructor concreto (HTML, texto, etc.)
     * @param oferta      programas académicos que se mostrarán
     */
    public void construirPaginaInicio(ConstructorPagina constructor, List<ProgramaAcademico> oferta) {
        constructor.reiniciar();
        constructor.definirTitulo("Universidad CUH");
        constructor.definirPaleta(PaletaColores.paletaCuh());

        // Sección de bienvenida
        constructor.agregarSeccion(new SeccionPagina("bienvenida", "Bienvenido a CUH",
                List.of("Conoce nuestras licenciaturas, ingenierías, maestrías y doctorados.")));

        // Una sección (y un botón de menú) por cada nivel que tenga programas
        for (NivelAcademico nivel : NivelAcademico.values()) {
            List<String> tarjetas = new ArrayList<>();
            for (ProgramaAcademico programa : oferta) {
                if (programa.getNivel() == nivel) {
                    tarjetas.add(programa.resumen());
                }
            }
            if (!tarjetas.isEmpty()) {
                String id = "oferta-" + nivel.name().toLowerCase();
                constructor.agregarBoton(new BotonPagina(nivel.getEtiquetaPlural(), "#" + id, false));
                constructor.agregarSeccion(new SeccionPagina(id, nivel.getEtiquetaPlural(), tarjetas));
            }
        }

        // Botón destacado hacia el apartado de candidatos
        constructor.agregarBoton(new BotonPagina("Chico y Chica CUH", "chico_chica_cuh.html", true));
        constructor.definirPiePagina(PIE_PAGINA);
    }

    /**
     * Receta de la página "Chico y Chica CUH": presentación, 15 tarjetas de
     * candidatos con espacio para foto y una sección de votación próxima.
     *
     * @param constructor constructor concreto (HTML, texto, etc.)
     */
    public void construirPaginaChicoChicaCuh(ConstructorPagina constructor) {
        constructor.reiniciar();
        constructor.definirTitulo("Chico y Chica CUH");
        constructor.definirPaleta(PaletaColores.paletaCuh());

        constructor.agregarBoton(new BotonPagina("Inicio", "pagina_inicio_cuh.html", false));
        constructor.agregarBoton(new BotonPagina("Candidatos", "#candidatos", true));

        constructor.agregarSeccion(new SeccionPagina("presentacion", "Conoce a los candidatos",
                List.of("Estos son los quince candidatos de esta edición.")));

        // Quince tarjetas numeradas con espacio reservado para la foto
        List<String> candidatos = new ArrayList<>();
        for (int numero = 1; numero <= TOTAL_CANDIDATOS; numero++) {
            candidatos.add(String.format("Candidato %02d · [espacio para foto]", numero));
        }
        constructor.agregarSeccion(new SeccionPagina("candidatos", "Candidatos", candidatos));

        constructor.agregarSeccion(new SeccionPagina("votacion", "Votación",
                List.of("Próximamente: vota por tu favorito.")));
        constructor.definirPiePagina(PIE_PAGINA);
    }
}
