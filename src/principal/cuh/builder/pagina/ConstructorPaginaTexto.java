package cuh.builder.pagina;

import java.util.ArrayList;
import java.util.List;

/**
 * CONSTRUCTOR CONCRETO #2 del Caso 3: en lugar de HTML, genera un esquema en
 * texto plano con la estructura de la página (título, menú, secciones).
 *
 * <p>Sirve para revisar rápidamente el "mapa" de la página, y demuestra que el
 * mismo Director puede producir una representación completamente distinta.</p>
 */
public final class ConstructorPaginaTexto implements ConstructorPagina {

    // Estado acumulado paso a paso por el Director.
    private String titulo;
    private final List<BotonPagina> botones = new ArrayList<>();
    private final List<SeccionPagina> secciones = new ArrayList<>();
    private String piePagina;

    /** Al crearse, el constructor queda listo para usarse. */
    public ConstructorPaginaTexto() {
        reiniciar();
    }

    @Override
    public void reiniciar() {
        titulo = null;
        botones.clear();
        secciones.clear();
        piePagina = "";
    }

    @Override
    public void definirTitulo(String titulo) {
        this.titulo = titulo;
    }

    @Override
    public void definirPaleta(PaletaColores paleta) {
        // El esquema de texto no usa colores: se ignora este paso a propósito.
        // Es normal en el patrón Builder que un constructor concreto no necesite
        // todos los pasos que declara la interfaz.
    }

    @Override
    public void agregarBoton(BotonPagina boton) {
        botones.add(boton);
    }

    @Override
    public void agregarSeccion(SeccionPagina seccion) {
        secciones.add(seccion);
    }

    @Override
    public void definirPiePagina(String texto) {
        this.piePagina = texto == null ? "" : texto;
    }

    @Override
    public PaginaWeb obtenerResultado() {
        if (titulo == null || titulo.isBlank()) {
            throw new IllegalStateException("No se puede construir el esquema: falta el título");
        }
        StringBuilder texto = new StringBuilder();

        texto.append("=== ").append(titulo).append(" ===\n\n");

        texto.append("MENÚ\n");
        for (BotonPagina boton : botones) {
            texto.append("  [").append(boton.texto()).append("] -> ").append(boton.destino()).append('\n');
        }

        for (SeccionPagina seccion : secciones) {
            texto.append("\nSECCIÓN (#").append(seccion.id()).append("): ").append(seccion.titulo()).append('\n');
            for (String elemento : seccion.elementos()) {
                texto.append("  * ").append(elemento).append('\n');
            }
        }

        if (!piePagina.isBlank()) {
            texto.append("\n--- ").append(piePagina).append(" ---\n");
        }

        PaginaWeb pagina = new PaginaWeb(titulo, FormatoPagina.TEXTO, texto.toString());
        reiniciar();
        return pagina;
    }
}
