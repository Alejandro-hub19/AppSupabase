# Alumnos Supabase (Android + Volley)

## Capturas de la app en ejecución

| Captura 1 | Captura 2 (emulador) |
|:---:|:---:|
| <img src="docs/captura_app_1.png" width="280" alt="App mostrando los alumnos"> | <img src="docs/captura_app.png" width="280" alt="App en el emulador Pixel 9 Pro"> |



App nativa Android (Java) que consume la API REST de Supabase (tabla `alumnos`) con **Volley**,
procesa el JSON con `JSONArray`/`JSONObject` y lo muestra en un `TextView`.

## Configuración
1. Crea un proyecto en https://supabase.com y ejecuta `supabase/alumnos.sql` en el SQL Editor
   (crea la tabla, activa RLS con política de solo lectura e inserta datos de ejemplo).
2. Copia `local.properties.example` a `local.properties` y completa `SUPABASE_URL` y `SUPABASE_KEY`
   (clave publicable/anon; nunca la `service_role`). Este archivo está en `.gitignore`.
3. Abre la carpeta en Android Studio, sincroniza Gradle y ejecuta en emulador o dispositivo.

## Archivos clave
- `app/src/main/java/ec/edu/uteq/alumnos/MainActivity.java`: petición GET con Volley, parseo JSON y manejo de errores.
- `app/src/main/AndroidManifest.xml`: permiso `INTERNET`.

