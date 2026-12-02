# Flujo agéntico para construir casos de uso del patrón Builder

Este documento describe el flujo de trabajo con el que se construyó el
proyecto y que puedes **reutilizar para agregar nuevos casos de uso**. Un flujo
agéntico es un ciclo en el que un agente de IA planifica, genera, ejecuta,
verifica y corrige por su cuenta, usando herramientas reales (compilador,
pruebas, archivos, git) en lugar de solo escribir código "a ciegas".

## Etapas

```mermaid
flowchart LR
    A[1. Entender<br/>requisitos] --> B[2. Elegir casos<br/>y diseñar]
    B --> C[3. Generar<br/>código]
    C --> D[4. Compilar]
    D --> E[5. Probar]
    E -->|fallas o avisos| F[6. Corregir]
    F --> D
    E -->|todo en verde| G[7. Documentar<br/>UML + infografía]
    G --> H[8. Verificar<br/>y versionar]
```

| # | Etapa | Qué hace el agente | Criterio de salida |
|---|-------|--------------------|--------------------|
| 1 | Entender | Lista los entregables: código comentado en español, UML, README, infografía, estructura de carpetas | Checklist de entregables |
| 2 | Diseñar | Elige los casos (genérico + tema del proyecto personal), define paquetes y participantes del patrón | Cada caso tiene Producto, Builder y (si aplica) Director |
| 3 | Generar | Escribe las clases con comentarios y nombres en español | Todos los archivos existen |
| 4 | Compilar | Ejecuta `javac -Xlint:all` | Cero errores y cero avisos |
| 5 | Probar | Ejecuta `EjecutorPruebas` y la demostración | 100 % de pruebas en verde |
| 6 | Corregir | Lee el error, arregla la causa y repite 4–5 | Vuelve a verde |
| 7 | Documentar | Escribe UML, `.md` e infografía a partir del código ya verificado | Documentos coinciden con el código real |
| 8 | Verificar | Revisa estructura, comentarios y resultados; hace *commit* | Árbol de archivos igual al del README |

## Qué pasó en esta ejecución

- **Primera compilación:** correcta, pero con 5 avisos de `-Xlint:all` (escape de `this` en constructores y un aviso de serialización). Se corrigieron haciendo `final` los constructores concretos y documentando la anotación `@SuppressWarnings("serial")`.
- **Primera ejecución:** las pruebas pasaron (21/21), pero los acentos salían como `?` en la consola. Se corrigió forzando UTF-8 en el script.
- **Revisión visual:** se renderizó la página generada y la infografía en un navegador sin interfaz; se ajustaron las etiquetas de las flechas de la infografía que se encimaban.

## Plantilla para agregar un nuevo caso de uso

Copia este mensaje al agente, cambiando lo marcado:

```text
Agrega un caso de uso nuevo al proyecto patron-builder-cuh:
- Tema: <TEMA>
- Variante del patrón: <GoF con Director | Fluida>
- Paquete: cuh.builder.<nombre>
Reglas: nombres y comentarios en español, producto inmutable si es posible,
validaciones con mensajes claros. Escribe pruebas en src/pruebas, compila con
-Xlint:all sin avisos, ejecuta todo, actualiza README.md, docs/CASOS_DE_USO.md,
los diagramas UML y haz commit.
```

## Buenas prácticas del flujo

1. **Verificar antes de documentar:** los documentos se escriben después de que el código compila y pasa pruebas.
2. **Cambios pequeños, ciclo corto:** compilar y probar después de cada ajuste.
3. **Sin dependencias externas:** el proyecto solo necesita el JDK, así que cualquiera puede reproducir el resultado.
4. **Evidencia, no suposiciones:** el resultado de las pruebas y las capturas respaldan lo que dice la documentación.
