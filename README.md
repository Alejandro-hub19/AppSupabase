# ACTIVIDAD01-S7-APPMOVIL — UTEQ Noticias

App Android nativa en **Kotlin** (vistas XML) que lista, desde **Supabase** (proyecto `PRACTICA-S7-APPMOVIL`), los contenidos de la API UTEQ:

| Pestaña  | Tabla Supabase    | Registros                                   | Contenido de cada ítem |
|----------|-------------------|---------------------------------------------|------------------------|
| Noticias | `noticias`        | Últimas 10 por `fecha_publicacion` desc     | Categoría, titular, portada, fecha, enlace web |
| Videos   | `videos_youtube`  | Últimos 10 por `fecha_publicacion` desc     | Título, portada, fecha, enlace YouTube |
| Revistas | `revistas`        | Últimas 10 por `anio` y `mes` desc          | Portada (izquierda), título, año, mes, enlace PDF |

## Funcionamiento
- `datos/Repositorio.kt` usa el **SDK de Supabase para Kotlin** (`postgrest-kt` + Ktor) con la clave publicable; las tablas solo permiten `SELECT` (RLS `lectura_publica`).
- `ListaFragment.kt` muestra cada listado en un **ListView** con adaptadores personalizados (`adaptador/Adaptadores.kt`, `BaseAdapter` + ViewHolder), deslizar-para-actualizar, estado de error y botón reintentar.
- Las imágenes se cargan con **Glide**; tocar el enlace o la portada abre la noticia, el video (YouTube) o la revista mediante un **Intent** `ACTION_VIEW`.
- Diseño responsivo: ancho máximo de contenido y medidas propias para tablets (`values-sw600dp`).

## Base de datos
Scripts en [`basededatos/`](basededatos): `01_uteq_tablas.sql` (estructura y RLS) y los `INSERT` de 37 noticias, 70 revistas y 100 videos, ya cargados en el proyecto Supabase.

## Capturas
| Noticias | Videos | Revistas |
|---|---|---|
| ![](capturas/noticias.png) | ![](capturas/videos.png) | ![](capturas/revistas.png) |
