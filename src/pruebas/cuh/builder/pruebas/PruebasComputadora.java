package cuh.builder.pruebas;

import cuh.builder.computadora.Computadora;
import cuh.builder.computadora.ConstructorComputadora;
import cuh.builder.computadora.ConstructorComputadoraGamer;
import cuh.builder.computadora.ConstructorComputadoraOficina;
import cuh.builder.computadora.IngenieroEnsamblador;

import static cuh.builder.pruebas.MiniPruebas.afirmarIgual;
import static cuh.builder.pruebas.MiniPruebas.afirmarVerdadero;

/**
 * Pruebas del Caso 1: Builder clásico (GoF) con Director.
 */
final class PruebasComputadora {

    private PruebasComputadora() {
    }

    /** Ejecuta todas las pruebas del Caso 1. */
    static void ejecutar(MiniPruebas pruebas) {
        pruebas.grupo("Caso 1 · Computadora (Builder GoF)");

        // El mismo Director se reutiliza en todas las pruebas: no guarda estado.
        IngenieroEnsamblador director = new IngenieroEnsamblador();

        pruebas.probar("El equipo completo gamer incluye gráfica dedicada", () -> {
            // Preparar: se elige el constructor concreto.
            ConstructorComputadora constructor = new ConstructorComputadoraGamer();
            // Actuar: el Director ejecuta la receta completa y se pide el resultado.
            director.ensamblarEquipoCompleto(constructor);
            Computadora equipo = constructor.obtenerResultado();
            // Verificar: los componentes corresponden al catálogo gamer.
            afirmarIgual("NVIDIA GeForce RTX 4080", equipo.getTarjetaGrafica(), "tarjeta gráfica");
            afirmarIgual(32, equipo.getMemoriaRamGb(), "memoria RAM");
        });

        pruebas.probar("El equipo básico de oficina conserva la gráfica integrada", () -> {
            ConstructorComputadora constructor = new ConstructorComputadoraOficina();
            director.ensamblarEquipoBasico(constructor);
            Computadora equipo = constructor.obtenerResultado();
            afirmarIgual("Integrada", equipo.getTarjetaGrafica(), "tarjeta gráfica");
            afirmarIgual(16, equipo.getMemoriaRamGb(), "memoria RAM");
        });

        pruebas.probar("Mismo Director, distintos constructores => distintos productos", () -> {
            ConstructorComputadora gamer = new ConstructorComputadoraGamer();
            ConstructorComputadora oficina = new ConstructorComputadoraOficina();
            director.ensamblarEquipoCompleto(gamer);
            director.ensamblarEquipoCompleto(oficina);
            afirmarVerdadero(!gamer.obtenerResultado().getProcesador()
                    .equals(oficina.obtenerResultado().getProcesador()), "los procesadores deben diferir");
        });

        pruebas.probar("El constructor es reutilizable y entrega objetos independientes", () -> {
            ConstructorComputadora constructor = new ConstructorComputadoraGamer();
            director.ensamblarEquipoCompleto(constructor);
            Computadora primera = constructor.obtenerResultado();
            // Se reutiliza el mismo constructor para una segunda computadora distinta.
            director.ensamblarEquipoBasico(constructor);
            Computadora segunda = constructor.obtenerResultado();
            // Verificar: ensamblar la segunda no debe alterar la primera.
            afirmarVerdadero(primera != segunda, "deben ser objetos distintos");
            afirmarIgual("NVIDIA GeForce RTX 4080", primera.getTarjetaGrafica(),
                    "la primera computadora no debe cambiar al ensamblar la segunda");
            afirmarIgual("Integrada", segunda.getTarjetaGrafica(), "la segunda no lleva gráfica dedicada");
        });
    }
}
