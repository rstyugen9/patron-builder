# Patrón Builder en Java · Caso CUH

Proyecto en **Java** que pone en práctica el **patrón de diseño Builder**
(Constructor) con tres casos de uso, uno de ellos basado en el proyecto
personal: la página web de la universidad **CUH**.

| Dato | Valor |
|------|-------|
| Autor | _(completar)_ |
| Materia | _(completar)_ |
| Profesor | _(completar)_ |
| Lenguaje | Java 17 o superior (probado con JDK 21) |
| Dependencias | Ninguna (solo el JDK) |

## Contenido

1. [Casos de uso](#casos-de-uso)
2. [Requisitos](#requisitos)
3. [Inicio rápido](#inicio-rápido)
4. [Estructura de archivos](#estructura-de-archivos)
5. [Documentación](#documentación)
6. [Pruebas](#pruebas)
7. [Convenciones del código](#convenciones-del-código)
8. [Subir el proyecto al repositorio](#subir-el-proyecto-al-repositorio)

## Casos de uso

| # | Caso | Variante del patrón | Paquete |
|---|------|---------------------|---------|
| 1 | Ensamblaje de **computadoras** | Clásica (GoF) con Director | `cuh.builder.computadora` |
| 2 | **Programas académicos** de CUH | Fluida con validación | `cuh.builder.programa` |
| 3 | **Páginas web** de CUH (HTML y texto) | Clásica (GoF), dos representaciones | `cuh.builder.pagina` |

Los casos 2 y 3 se integran: el Director del caso 3 construye la página de
inicio a partir de los programas académicos del caso 2. Detalle en
[`docs/CASOS_DE_USO.md`](docs/CASOS_DE_USO.md).

## Requisitos

- JDK 17 o superior (`java -version` y `javac -version` deben funcionar).
- Opcional: Bash para usar el script; en Windows basta con los comandos manuales.

## Inicio rápido

```bash
./compilar_y_probar.sh
```

El script compila, ejecuta las 21 pruebas y corre la demostración, que genera
los archivos de la carpeta `salida/` (ábrelos en el navegador).

**Comandos manuales (cualquier sistema operativo):**

```bash
mkdir compilado
find src -name "*.java" > fuentes.txt            # en Windows: dir /s /b src\*.java > fuentes.txt
javac --release 17 -encoding UTF-8 -d compilado @fuentes.txt
java -Dfile.encoding=UTF-8 -cp compilado cuh.builder.pruebas.EjecutorPruebas
java -Dfile.encoding=UTF-8 -cp compilado cuh.builder.aplicacion.Principal salida
```

## Estructura de archivos

```text
patron-builder-cuh/
├── README.md                      ← este archivo
├── compilar_y_probar.sh           ← compila, prueba y ejecuta todo
├── .gitignore                     ← ignora compilado/ y salida/
├── src/
│   ├── principal/                 ← código de la aplicación
│   │   └── cuh/builder/
│   │       ├── computadora/       ← CASO 1 (GoF con Director)
│   │       │   ├── Computadora.java                    (Producto)
│   │       │   ├── ConstructorComputadora.java         (Builder abstracto)
│   │       │   ├── ConstructorComputadoraGamer.java    (Builder concreto)
│   │       │   ├── ConstructorComputadoraOficina.java  (Builder concreto)
│   │       │   └── IngenieroEnsamblador.java           (Director)
│   │       ├── programa/          ← CASO 2 (Builder fluido)
│   │       │   ├── ProgramaAcademico.java              (Producto + Constructor anidado)
│   │       │   ├── NivelAcademico.java                 (enum)
│   │       │   ├── Modalidad.java                      (enum)
│   │       │   └── ProgramaInvalidoException.java      (errores de validación)
│   │       ├── pagina/            ← CASO 3 (GoF, dos representaciones)
│   │       │   ├── PaginaWeb.java                      (Producto)
│   │       │   ├── ConstructorPagina.java              (Builder abstracto)
│   │       │   ├── ConstructorPaginaHtml.java          (Builder concreto)
│   │       │   ├── ConstructorPaginaTexto.java         (Builder concreto)
│   │       │   ├── DirectorPaginaCuh.java              (Director)
│   │       │   ├── PaletaColores.java                  (record)
│   │       │   ├── BotonPagina.java                    (record)
│   │       │   ├── SeccionPagina.java                  (record)
│   │       │   └── FormatoPagina.java                  (enum)
│   │       └── aplicacion/
│   │           └── Principal.java                      (Cliente: demostración)
│   └── pruebas/                   ← pruebas automatizadas
│       └── cuh/builder/pruebas/
│           ├── MiniPruebas.java                        (mini marco de pruebas)
│           ├── PruebasComputadora.java
│           ├── PruebasProgramaAcademico.java
│           ├── PruebasPaginaWeb.java
│           └── EjecutorPruebas.java                    (punto de entrada)
└── docs/                          ← documentación
    ├── PATRON_BUILDER.md          ← teoría del patrón
    ├── CASOS_DE_USO.md            ← detalle de los 3 casos
    ├── PRUEBAS.md                 ← pruebas y resultados
    ├── FLUJO_AGENTICO.md          ← flujo de trabajo con agente y plantilla reutilizable
    ├── diagramas/
    │   ├── DIAGRAMAS_UML.md       ← todos los diagramas (Mermaid)
    │   └── *.puml                 ← los mismos en PlantUML (6 archivos)
    └── infografia/
        ├── infografia_patron_builder.html   ← infografía interactiva
        └── infografia_patron_builder.png    ← imagen de la infografía
```

Carpetas generadas (no se versionan): `compilado/` (clases `.class`) y
`salida/` (páginas HTML y esquema de texto).

## Documentación

| Documento | Contenido |
|-----------|-----------|
| [`docs/PATRON_BUILDER.md`](docs/PATRON_BUILDER.md) | Definición, problema, participantes, ventajas, relación con otros patrones |
| [`docs/infografia/`](docs/infografia/) | Infografía con la definición conceptual del patrón |
| [`docs/diagramas/DIAGRAMAS_UML.md`](docs/diagramas/DIAGRAMAS_UML.md) | 4 diagramas de clases y 2 de secuencia |
| [`docs/CASOS_DE_USO.md`](docs/CASOS_DE_USO.md) | Los tres casos explicados |
| [`docs/PRUEBAS.md`](docs/PRUEBAS.md) | Cómo probar y resultados |
| [`docs/FLUJO_AGENTICO.md`](docs/FLUJO_AGENTICO.md) | Flujo agéntico usado y plantilla para nuevos casos |

![Infografía](docs/infografia/infografia_patron_builder.png)

## Pruebas

21 pruebas automatizadas (4 + 8 + 9) cubren valores por defecto, validaciones,
inmutabilidad, reutilización de constructores, escape de HTML y generación de
archivos. Más información en [`docs/PRUEBAS.md`](docs/PRUEBAS.md).

## Convenciones del código

- Nombres de clases, métodos, variables, mensajes y comentarios **en español** (sin acentos ni ñ en los identificadores).
- Cada clase, método y campo relevante tiene comentario Javadoc o de línea.
- Productos inmutables siempre que es posible; copias defensivas de listas.
- Codificación de archivos: UTF-8.

## Subir el proyecto al repositorio

El proyecto ya incluye un repositorio git local con un primer *commit*. Para
publicarlo, crea un repositorio vacío en GitHub/GitLab y ejecuta:

```bash
git remote add origin <URL-de-tu-repositorio>
git branch -M main
git push -u origin main
```
