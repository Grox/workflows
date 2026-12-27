# Test project — Grox

Este proyecto aislado valida el flujo de proyectos independientes:

- La rama `project/test` es la identidad versionada del proyecto.
- `project-knowledge.json` describe componentes, anclajes, invariantes y relaciones.
- DCE debe consultar ese catálogo antes de localizar y leer únicamente el código relacionado.
- Los cambios se preparan sobre una revisión fijada y se publican en una rama candidata separada.

No es un proyecto de AI Lab ni depende de los directorios históricos `projects/` de AI Lab.
