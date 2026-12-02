# Patrón Builder (Constructor)

> Patrón de diseño **creacional** del catálogo GoF (*Gang of Four*).

![Infografía del patrón Builder](infografia/infografia_patron_builder.png)

*(Versión interactiva: [`infografia/infografia_patron_builder.html`](infografia/infografia_patron_builder.html))*

## 1. Definición conceptual

Builder **separa la construcción de un objeto complejo de su representación
final**, de modo que un mismo proceso de construcción paso a paso pueda crear
objetos distintos.

**Analogía:** al armar una computadora, el ingeniero sigue siempre la misma
lista de pasos (procesador, memoria, disco…); según el catálogo de piezas que
use, obtiene una máquina gamer o una de oficina.

## 2. Problema que resuelve

| Problema | Ejemplo |
|----------|---------|
| **Constructor telescópico**: demasiados parámetros, difíciles de leer y fáciles de intercambiar por error | `new Programa("X", 9, 320, null, null, false, "")` |
| **Objetos a medio construir**: constructor vacío + muchos *setters* permiten estados inválidos | Un programa sin nombre ni créditos |
| **Muchas variantes** de un mismo objeto con lógica de armado duplicada | Misma página en HTML y en texto |

## 3. Participantes

| Participante | Responsabilidad | Caso 1 | Caso 2 | Caso 3 |
|--------------|-----------------|--------|--------|--------|
| **Producto** | Objeto complejo resultante | `Computadora` | `ProgramaAcademico` | `PaginaWeb` |
| **Constructor abstracto** | Declara los pasos de construcción | `ConstructorComputadora` | *(no tiene: el constructor es una clase concreta)* | `ConstructorPagina` |
| **Constructor concreto** | Implementa los pasos y guarda el producto en obra | `ConstructorComputadoraGamer`, `ConstructorComputadoraOficina` | `ProgramaAcademico.Constructor` | `ConstructorPaginaHtml`, `ConstructorPaginaTexto` |
| **Director** | Conoce el orden de los pasos (la "receta") | `IngenieroEnsamblador` | *(el propio cliente encadena los pasos)* | `DirectorPaginaCuh` |
| **Cliente** | Elige el constructor, usa el Director y recibe el producto | `Principal` | `Principal` | `Principal` |

## 4. Colaboración

1. El **Cliente** crea un constructor concreto y un Director.
2. El Cliente pasa el constructor al **Director**.
3. El Director invoca los pasos en el orden de la receta.
4. El Cliente pide el resultado **al constructor** (no al Director) y lo recibe.

## 5. Variantes usadas en este proyecto

| Variante | Características | Dónde se aplica |
|----------|-----------------|-----------------|
| **Clásica (GoF) con Director** | Interfaz de constructor, constructores concretos y Director. Ideal para varias representaciones. | Casos 1 y 3 |
| **Fluida (estilo *Effective Java*)** | Constructor como clase anidada, métodos que devuelven `this`, validación en `construir()`. Ideal para parámetros opcionales. | Caso 2 |

## 6. Ventajas

- Código cliente **legible**: cada llamada indica qué dato se asigna.
- **Validación centralizada** antes de entregar el objeto.
- Permite productos **inmutables**.
- El mismo proceso produce **representaciones distintas** (Casos 1 y 3).
- Cumple el principio de responsabilidad única: construir y representar se separan.

## 7. Desventajas

- Más clases y más código que un constructor simple.
- Excesivo para objetos con dos o tres campos.
- El constructor debe reiniciarse para poder reutilizarse (aquí lo hace `obtenerResultado()`).

## 8. Cuándo usarlo

- El objeto tiene muchos parámetros, varios de ellos opcionales.
- Se necesita validar el conjunto de datos antes de crear el objeto.
- Un mismo proceso debe generar diferentes representaciones.

## 9. Relación con otros patrones

| Patrón | Diferencia |
|--------|------------|
| **Abstract Factory** | Crea familias de objetos de un solo golpe; Builder construye **un** objeto complejo en pasos. |
| **Factory Method** | Decide *qué clase* instanciar; Builder decide *cómo se arma* el objeto. |
| **Composite** | Los Builders suelen usarse para construir estructuras Composite (como las secciones de una página). |

## 10. Referencias

- Gamma, Helm, Johnson, Vlissides. *Design Patterns: Elements of Reusable Object-Oriented Software* (1994).
- Bloch, J. *Effective Java* — ítem sobre el uso de Builders cuando hay muchos parámetros.
