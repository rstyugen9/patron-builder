package cuh.builder.pruebas;

import cuh.builder.programa.Modalidad;
import cuh.builder.programa.NivelAcademico;
import cuh.builder.programa.ProgramaAcademico;
import cuh.builder.programa.ProgramaInvalidoException;

import static cuh.builder.pruebas.MiniPruebas.afirmarIgual;
import static cuh.builder.pruebas.MiniPruebas.afirmarLanza;
import static cuh.builder.pruebas.MiniPruebas.afirmarVerdadero;

/**
 * Pruebas del Caso 2: Builder fluido con validación.
 */
final class PruebasProgramaAcademico {

    private PruebasProgramaAcademico() {
    }

    /** Crea un constructor con todos los campos obligatorios ya llenos. */
    private static ProgramaAcademico.Constructor constructorValido() {
        return ProgramaAcademico.constructor()
                .nombre("Ingeniería en Sistemas")
                .nivel(NivelAcademico.INGENIERIA)
                .duracionSemestres(9)
                .creditos(320)
                .agregarMateriaClave("Sistemas Operativos");
    }

    /** Ejecuta todas las pruebas del Caso 2. */
    static void ejecutar(MiniPruebas pruebas) {
        pruebas.grupo("Caso 2 · ProgramaAcademico (Builder fluido)");

        pruebas.probar("Aplica los valores por defecto de los campos opcionales", () -> {
            ProgramaAcademico programa = constructorValido().construir();
            afirmarIgual(Modalidad.PRESENCIAL, programa.getModalidad(), "modalidad por defecto");
            afirmarIgual("Campus Central", programa.getCampus(), "campus por defecto");
            afirmarVerdadero(!programa.isBecaDisponible(), "sin beca por defecto");
        });

        pruebas.probar("Respeta los valores opcionales indicados", () -> {
            ProgramaAcademico programa = constructorValido()
                    .modalidad(Modalidad.EN_LINEA).campus("Campus Norte").becaDisponible(true).construir();
            afirmarIgual(Modalidad.EN_LINEA, programa.getModalidad(), "modalidad");
            afirmarIgual("Campus Norte", programa.getCampus(), "campus");
            afirmarVerdadero(programa.isBecaDisponible(), "con beca");
        });

        pruebas.probar("Rechaza un programa sin nombre", () -> {
            // Un nombre en blanco debe incumplir únicamente la regla del nombre.
            ProgramaInvalidoException e = afirmarLanza(ProgramaInvalidoException.class,
                    () -> constructorValido().nombre("  ").construir(), "debe exigir nombre");
            afirmarIgual(1, e.getErrores().size(), "solo falla la regla del nombre");
        });

        pruebas.probar("Informa todos los errores a la vez", () -> {
            ProgramaInvalidoException e = afirmarLanza(ProgramaInvalidoException.class,
                    () -> ProgramaAcademico.constructor().construir(), "un constructor vacío es inválido");
            afirmarIgual(5, e.getErrores().size(), "nombre, nivel, duración, créditos y materias");
        });

        pruebas.probar("Rechaza duraciones fuera del rango 1-12", () -> {
            afirmarLanza(ProgramaInvalidoException.class,
                    () -> constructorValido().duracionSemestres(0).construir(), "0 semestres");
            afirmarLanza(ProgramaInvalidoException.class,
                    () -> constructorValido().duracionSemestres(13).construir(), "13 semestres");
        });

        pruebas.probar("El programa es inmutable: la lista de materias no se puede modificar", () -> {
            ProgramaAcademico programa = constructorValido().construir();
            afirmarLanza(UnsupportedOperationException.class,
                    () -> programa.getMateriasClave().add("Intrusa"), "lista inmutable");
        });

        pruebas.probar("Seguir usando el constructor no altera un programa ya creado", () -> {
            ProgramaAcademico.Constructor constructor = constructorValido();
            ProgramaAcademico programa = constructor.construir();
            // Se modifica el constructor DESPUÉS de construir: el producto no debe enterarse
            // porque guardó una copia defensiva de los datos.
            constructor.agregarMateriaClave("Materia posterior").nombre("Otro nombre");
            afirmarIgual(1, programa.getMateriasClave().size(), "sigue con una sola materia");
            afirmarIgual("Ingeniería en Sistemas", programa.getNombre(), "el nombre no cambia");
        });

        pruebas.probar("Ignora materias vacías", () -> {
            ProgramaAcademico programa = constructorValido().agregarMateriaClave("   ").agregarMateriaClave(null).construir();
            afirmarIgual(1, programa.getMateriasClave().size(), "solo la materia válida");
        });
    }
}
