#!/usr/bin/env bash
# ----------------------------------------------------------------------
# Compila el proyecto, ejecuta las pruebas y corre la demostración.
# Solo requiere un JDK 17 o superior (no usa Maven ni librerías externas).
#
# Uso:  ./compilar_y_probar.sh
# ----------------------------------------------------------------------
set -euo pipefail

# Se trabaja siempre desde la carpeta donde está este script.
cd "$(dirname "$0")"

echo ">> 1/4 Limpiando compilaciones anteriores"
rm -rf compilado salida
mkdir -p compilado

echo ">> 2/4 Compilando (codigo principal + pruebas)"
find src -name "*.java" > compilado/fuentes.txt
javac --release 17 -encoding UTF-8 -Xlint:all -d compilado @compilado/fuentes.txt

# Se fuerza UTF-8 en la salida para que los acentos se vean bien en cualquier consola.
OPCIONES_JAVA="-Dfile.encoding=UTF-8 -Dstdout.encoding=UTF-8"

echo ">> 3/4 Ejecutando pruebas"
java $OPCIONES_JAVA -cp compilado cuh.builder.pruebas.EjecutorPruebas

echo ">> 4/4 Ejecutando la demostracion"
java $OPCIONES_JAVA -cp compilado cuh.builder.aplicacion.Principal salida
