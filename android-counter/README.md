# Mi Contador

Aplicación Android nativa, pequeña y completamente offline.

## Funciones

- Sumar o restar una unidad.
- Reiniciar el contador.
- Guardar el valor localmente para conservarlo al cerrar y volver a abrir la aplicación.
- Proteger los límites del tipo entero para evitar desbordamientos.

## Compilación centralizada por DCE

Este repositorio no define un workflow de GitHub Actions por proyecto. DCE EXTERNAL APPLY detecta el proyecto Android a partir de `target.project_root`, ejecuta las pruebas unitarias, compila el APK debug y lo devuelve como artefacto del workflow central.
