# Casos de uso

El proyecto implementa **tres casos de uso**. El Caso 1 es el ejemplo didáctico
clásico; los Casos 2 y 3 son el **caso elegido**, basado en el proyecto
personal: la página web de la universidad **CUH**.

| # | Caso | Variante | Paquete |
|---|------|----------|---------|
| 1 | Ensamblaje de computadoras | GoF con Director | `cuh.builder.computadora` |
| 2 | Programas académicos de CUH | Fluida con validación | `cuh.builder.programa` |
| 3 | Páginas web de CUH | GoF, dos representaciones | `cuh.builder.pagina` |

---

## Caso 1 · Ensamblaje de computadoras

**Objetivo:** mostrar la estructura clásica del patrón.

- **Por qué Builder:** una computadora se arma en pasos ordenados y puede tener
  distintas configuraciones.
- **Director:** `IngenieroEnsamblador` con dos recetas: `ensamblarEquipoBasico`
  (sin gráfica dedicada) y `ensamblarEquipoCompleto`.
- **Constructores:** `ConstructorComputadoraGamer` y `ConstructorComputadoraOficina`.
- **Detalle de diseño:** el constructor y los *setters* de `Computadora` tienen
  visibilidad de paquete, así que solo los builders pueden modificarla.

```java
IngenieroEnsamblador director = new IngenieroEnsamblador();
ConstructorComputadora constructor = new ConstructorComputadoraGamer();
director.ensamblarEquipoCompleto(constructor);
Computadora equipo = constructor.obtenerResultado();
```

---

## Caso 2 · Programas académicos de CUH

**Objetivo:** modelar la oferta educativa (licenciaturas, ingenierías,
maestrías y doctorados) de la página de CUH.

- **Por qué Builder:** `ProgramaAcademico` tiene 5 campos obligatorios y 4
  opcionales con valores por defecto.
- **Reglas de validación** (se informan todas juntas en `ProgramaInvalidoException`):
  nombre obligatorio, nivel obligatorio, duración entre 1 y 12 semestres,
  créditos mayores que cero, al menos una materia clave, modalidad y campus no vacíos.
- **Valores por defecto:** modalidad `PRESENCIAL`, campus `"Campus Central"`, sin beca.
- **Inmutabilidad:** la lista de materias es una copia inmutable.

```java
ProgramaAcademico programa = ProgramaAcademico.constructor()
        .nombre("Maestría en Ciencias de la Computación")
        .nivel(NivelAcademico.MAESTRIA)
        .duracionSemestres(4)
        .creditos(90)
        .agregarMateriaClave("Inteligencia Artificial")
        .modalidad(Modalidad.MIXTA)
        .construir();
```

---

## Caso 3 · Páginas web de CUH

**Objetivo:** construir las páginas del sitio con la misma receta en
**dos representaciones**: HTML y esquema de texto.

- **Director:** `DirectorPaginaCuh` con dos recetas:
  - `construirPaginaInicio`: bienvenida y una sección por nivel académico
    (usa los `ProgramaAcademico` del Caso 2).
  - `construirPaginaChicoChicaCuh`: 15 tarjetas de candidatos con espacio para foto.
- **Constructores:** `ConstructorPaginaHtml` (HTML + CSS) y `ConstructorPaginaTexto`.
- **Paleta CUH:** fondo crema y colores cálidos (granate, naranja, mostaza);
  sin azul, morado ni blanco puro.
- **Seguridad:** el HTML escapa todo texto, no incluye scripts y los botones
  rechazan destinos como `javascript:`.

```java
DirectorPaginaCuh director = new DirectorPaginaCuh();
ConstructorPaginaHtml constructor = new ConstructorPaginaHtml();
director.construirPaginaInicio(constructor, oferta);
constructor.obtenerResultado().guardarEn(Path.of("salida/pagina_inicio_cuh.html"));
```

Al ejecutar el programa se generan en `salida/`:

| Archivo | Contenido |
|---------|-----------|
| `pagina_inicio_cuh.html` | Página de inicio con la oferta académica |
| `chico_chica_cuh.html` | Apartado "Chico y Chica CUH" |
| `esquema_pagina_inicio.txt` | Estructura de la página de inicio en texto |

> Los datos de la oferta académica son **ejemplos ficticios** de demostración.
