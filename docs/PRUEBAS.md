# Pruebas

## Cómo ejecutarlas

```bash
./compilar_y_probar.sh
```

O manualmente, en cualquier sistema con JDK 17 o superior:

```bash
mkdir compilado
find src -name "*.java" > fuentes.txt
javac --release 17 -encoding UTF-8 -d compilado @fuentes.txt
java -Dfile.encoding=UTF-8 -cp compilado cuh.builder.pruebas.EjecutorPruebas
```

El ejecutor termina con código de salida `0` si todo pasa y `1` si algo falla.

## Marco de pruebas

Para que el proyecto funcione con solo el JDK, se incluye un mini marco
(`MiniPruebas`) con `probar`, `afirmarVerdadero`, `afirmarIgual` y
`afirmarLanza`. Si prefieres JUnit 5, cada caso se traduce directamente a un
método `@Test`.

## Resultado de la última ejecución

**21 pruebas ejecutadas · 21 correctas · 0 fallidas**. El código compila con
`-Xlint:all` sin avisos.

### Caso 1 · Computadora (4)

- Equipo completo gamer incluye gráfica dedicada.
- Equipo básico de oficina conserva la gráfica integrada.
- Mismo Director con distintos constructores produce productos distintos.
- El constructor es reutilizable y entrega objetos independientes.

### Caso 2 · ProgramaAcademico (8)

- Valores por defecto de los campos opcionales.
- Respeta los valores opcionales indicados.
- Rechaza un programa sin nombre.
- Informa todos los errores a la vez (5 en un constructor vacío).
- Rechaza duraciones fuera de 1–12.
- Lista de materias inmutable.
- Seguir usando el constructor no altera un programa ya creado.
- Ignora materias vacías.

### Caso 3 · PaginaWeb (9)

- HTML con título, botones, secciones y paleta CUH.
- Misma receta produce un esquema de texto.
- Exactamente 15 candidatos en "Chico y Chica CUH".
- El HTML escapa el texto (sin inyección).
- Botón rechaza destinos peligrosos.
- Paleta y sección validan sus datos.
- Sin título, `obtenerResultado()` lanza `IllegalStateException`.
- El constructor se reinicia tras entregar una página.
- `guardarEn` escribe el archivo en UTF-8 con el mismo contenido.

## Verificaciones adicionales realizadas

- Se ejecutó la demostración completa (`Principal`) y se generaron los tres archivos de `salida/`.
- Se abrió la página de inicio en un navegador sin interfaz y se revisó una captura: encabezado granate, botones naranja y mostaza, fondo crema y tarjetas.

## Limitaciones

- No se mide cobertura de código.
- Los diagramas UML están escritos como texto (Mermaid/PlantUML); no se renderizaron durante la generación del proyecto.
