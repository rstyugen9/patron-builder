# Diagramas UML del proyecto

Este documento reúne los diagramas necesarios para entender el proyecto. Cada
diagrama existe en **dos formatos**:

| Formato | Dónde | Cómo verlo |
|---------|-------|-----------|
| **Mermaid** | En este mismo archivo | GitHub y GitLab lo dibujan automáticamente al abrir el `.md` |
| **PlantUML** | Archivos `.puml` de esta carpeta | Extensión "PlantUML" de VS Code, o <https://www.plantuml.com/plantuml> pegando el contenido |

> **Nota:** los diagramas están escritos como texto (no son imágenes), por lo
> que se versionan con git y se pueden editar fácilmente.

## Índice

1. [Estructura general del patrón Builder](#1-estructura-general-del-patrón-builder) · `01_patron_builder_general.puml`
2. [Caso 1 · Computadora (Builder GoF)](#2-caso-1--computadora-builder-gof) · `02_caso1_computadora.puml`
3. [Caso 2 · ProgramaAcademico (Builder fluido)](#3-caso-2--programaacademico-builder-fluido) · `03_caso2_programa_academico.puml`
4. [Caso 3 · PaginaWeb CUH (Builder GoF)](#4-caso-3--paginaweb-cuh-builder-gof) · `04_caso3_pagina_web.puml`
5. [Secuencia del Caso 3](#5-secuencia-del-caso-3) · `05_secuencia_caso3.puml`
6. [Secuencia del Caso 2](#6-secuencia-del-caso-2) · `06_secuencia_caso2.puml`

---

## 1. Estructura general del patrón Builder

Muestra los cinco participantes: **Cliente**, **Director**, **Constructor
abstracto**, **Constructores concretos** y **Producto**.

```mermaid
classDiagram
    class Cliente
    class Director {
        +construir(constructor ConstructorAbstracto)
    }
    class ConstructorAbstracto {
        <<interface>>
        +reiniciar()
        +construirParteA()
        +construirParteB()
        +construirParteC()
        +obtenerResultado() Producto
    }
    class ConstructorConcretoX {
        -producto Producto
    }
    class ConstructorConcretoY {
        -producto Producto
    }
    class Producto {
        -parteA
        -parteB
        -parteC
    }

    Cliente --> Director : 1. crea y configura
    Cliente --> ConstructorConcretoX : 2. elige el constructor
    Director o--> ConstructorAbstracto : 3. dirige los pasos
    ConstructorConcretoX ..|> ConstructorAbstracto
    ConstructorConcretoY ..|> ConstructorAbstracto
    ConstructorConcretoX ..> Producto : crea
    ConstructorConcretoY ..> Producto : crea
```

---

## 2. Caso 1 · Computadora (Builder GoF)

Paquete `cuh.builder.computadora`. El Director `IngenieroEnsamblador` conoce el
orden de ensamblaje; cada constructor concreto decide los componentes.

```mermaid
classDiagram
    class IngenieroEnsamblador {
        <<Director>>
        +ensamblarEquipoBasico(constructor ConstructorComputadora)
        +ensamblarEquipoCompleto(constructor ConstructorComputadora)
    }
    class ConstructorComputadora {
        <<interface>>
        +reiniciar()
        +construirProcesador()
        +construirMemoria()
        +construirAlmacenamiento()
        +construirTarjetaGrafica()
        +instalarSistemaOperativo()
        +obtenerResultado() Computadora
    }
    class ConstructorComputadoraGamer {
        -computadora Computadora
    }
    class ConstructorComputadoraOficina {
        -computadora Computadora
    }
    class Computadora {
        -procesador String
        -memoriaRamGb int
        -almacenamientoGb int
        -tarjetaGrafica String
        -sistemaOperativo String
        +getProcesador() String
        +getMemoriaRamGb() int
        +getAlmacenamientoGb() int
        +getTarjetaGrafica() String
        +getSistemaOperativo() String
    }
    class Principal {
        <<Cliente>>
    }

    Principal --> IngenieroEnsamblador
    Principal --> ConstructorComputadoraGamer
    Principal --> ConstructorComputadoraOficina
    IngenieroEnsamblador o--> ConstructorComputadora
    ConstructorComputadoraGamer ..|> ConstructorComputadora
    ConstructorComputadoraOficina ..|> ConstructorComputadora
    ConstructorComputadoraGamer ..> Computadora : crea
    ConstructorComputadoraOficina ..> Computadora : crea
```

---

## 3. Caso 2 · ProgramaAcademico (Builder fluido)

Paquete `cuh.builder.programa`. El constructor es una **clase anidada
estática** (`ProgramaAcademico.Constructor`) y el producto es **inmutable**.

```mermaid
classDiagram
    class ProgramaAcademico {
        <<Producto inmutable>>
        -nombre String
        -nivel NivelAcademico
        -duracionSemestres int
        -creditos int
        -materiasClave List~String~
        -modalidad Modalidad
        -campus String
        -becaDisponible boolean
        -descripcion String
        -ProgramaAcademico(c Constructor)
        +constructor()$ Constructor
        +resumen() String
    }
    class Constructor {
        <<Builder fluido>>
        +nombre(String) Constructor
        +nivel(NivelAcademico) Constructor
        +duracionSemestres(int) Constructor
        +creditos(int) Constructor
        +agregarMateriaClave(String) Constructor
        +modalidad(Modalidad) Constructor
        +campus(String) Constructor
        +becaDisponible(boolean) Constructor
        +descripcion(String) Constructor
        +construir() ProgramaAcademico
        -validar() List~String~
    }
    class NivelAcademico {
        <<enumeration>>
        LICENCIATURA
        INGENIERIA
        MAESTRIA
        DOCTORADO
    }
    class Modalidad {
        <<enumeration>>
        PRESENCIAL
        EN_LINEA
        MIXTA
    }
    class ProgramaInvalidoException {
        -errores List~String~
        +getErrores() List~String~
    }

    ProgramaAcademico -- Constructor : clase anidada
    Constructor ..> ProgramaAcademico : crea
    Constructor ..> ProgramaInvalidoException : lanza
    ProgramaAcademico --> NivelAcademico
    ProgramaAcademico --> Modalidad
    RuntimeException <|-- ProgramaInvalidoException
```

---

## 4. Caso 3 · PaginaWeb CUH (Builder GoF)

Paquete `cuh.builder.pagina`. **Misma receta, dos representaciones**: HTML y
esquema de texto. El Director consume los `ProgramaAcademico` del Caso 2.

```mermaid
classDiagram
    class DirectorPaginaCuh {
        <<Director>>
        +TOTAL_CANDIDATOS$ int
        +construirPaginaInicio(constructor ConstructorPagina, oferta List~ProgramaAcademico~)
        +construirPaginaChicoChicaCuh(constructor ConstructorPagina)
    }
    class ConstructorPagina {
        <<interface>>
        +reiniciar()
        +definirTitulo(String)
        +definirPaleta(PaletaColores)
        +agregarBoton(BotonPagina)
        +agregarSeccion(SeccionPagina)
        +definirPiePagina(String)
        +obtenerResultado() PaginaWeb
    }
    class ConstructorPaginaHtml {
        -generarHtml() String
        -generarCss() String
        -escapar(String)$ String
    }
    class ConstructorPaginaTexto
    class PaginaWeb {
        <<Producto>>
        -titulo String
        -formato FormatoPagina
        -contenido String
        +guardarEn(archivo Path)
    }
    class FormatoPagina {
        <<enumeration>>
        HTML
        TEXTO
    }
    class PaletaColores {
        <<record>>
        +paletaCuh()$ PaletaColores
    }
    class BotonPagina {
        <<record>>
    }
    class SeccionPagina {
        <<record>>
    }
    class ProgramaAcademico {
        <<Caso 2>>
    }

    DirectorPaginaCuh o--> ConstructorPagina
    DirectorPaginaCuh ..> ProgramaAcademico : lee la oferta
    ConstructorPaginaHtml ..|> ConstructorPagina
    ConstructorPaginaTexto ..|> ConstructorPagina
    ConstructorPaginaHtml ..> PaginaWeb : crea
    ConstructorPaginaTexto ..> PaginaWeb : crea
    PaginaWeb --> FormatoPagina
    ConstructorPagina ..> PaletaColores
    ConstructorPagina ..> BotonPagina
    ConstructorPagina ..> SeccionPagina
```

---

## 5. Secuencia del Caso 3

Construcción y guardado de la página de inicio de CUH.

```mermaid
sequenceDiagram
    actor Cliente as Principal (Cliente)
    participant Director as DirectorPaginaCuh
    participant Constructor as ConstructorPaginaHtml
    participant Pagina as PaginaWeb

    Cliente->>Constructor: new ConstructorPaginaHtml()
    Cliente->>Director: construirPaginaInicio(constructor, oferta)
    activate Director
    Director->>Constructor: reiniciar()
    Director->>Constructor: definirTitulo("Universidad CUH")
    Director->>Constructor: definirPaleta(paletaCuh())
    Director->>Constructor: agregarSeccion(bienvenida)
    loop por cada nivel académico con programas
        Director->>Constructor: agregarBoton(nivel)
        Director->>Constructor: agregarSeccion(oferta del nivel)
    end
    Director->>Constructor: agregarBoton("Chico y Chica CUH")
    Director->>Constructor: definirPiePagina(texto)
    Director-->>Cliente: (listo)
    deactivate Director

    Cliente->>Constructor: obtenerResultado()
    activate Constructor
    Constructor->>Constructor: generarHtml()
    Constructor->>Pagina: new PaginaWeb(titulo, HTML, html)
    Constructor->>Constructor: reiniciar()
    Constructor-->>Cliente: PaginaWeb
    deactivate Constructor

    Cliente->>Pagina: guardarEn("salida/pagina_inicio_cuh.html")
```

---

## 6. Secuencia del Caso 2

Encadenamiento fluido y validación al llamar a `construir()`.

```mermaid
sequenceDiagram
    actor Cliente as Principal (Cliente)
    participant Clase as ProgramaAcademico (clase)
    participant Constructor
    participant Programa as ProgramaAcademico (objeto)

    Cliente->>Clase: constructor()
    Clase-->>Cliente: Constructor nuevo
    Cliente->>Constructor: nombre(...)
    Cliente->>Constructor: nivel(...)
    Cliente->>Constructor: duracionSemestres(...)
    Cliente->>Constructor: creditos(...)
    Cliente->>Constructor: agregarMateriaClave(...)
    Note right of Constructor: cada método devuelve<br/>el mismo Constructor
    Cliente->>Constructor: construir()
    activate Constructor
    Constructor->>Constructor: validar()
    alt hay errores
        Constructor-->>Cliente: lanza ProgramaInvalidoException (todos los errores)
    else datos válidos
        Constructor->>Programa: new ProgramaAcademico(this)
        Constructor-->>Cliente: ProgramaAcademico inmutable
    end
    deactivate Constructor
```
