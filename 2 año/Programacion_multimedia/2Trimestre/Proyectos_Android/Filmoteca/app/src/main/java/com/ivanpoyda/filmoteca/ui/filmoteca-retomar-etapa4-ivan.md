# Filmoteca: por dónde retomar

Ivan, lo dejaste en la **etapa 4**: tarjeta de texto con título, año · director y descripción. Tu código estaba bien; solo sobraba `import kotlin.toString`.

## Ojo: antes de la etapa 5 hay un paso intermedio

En el HTML se llama «Preparamos los datos para la parte siguiente». No saltes todavía al icono local, porque la etapa 5 ya trabaja con el modelo completo.

1. Crea `model/Pellicula.kt` con el paquete adaptado a tu proyecto:
   `package com.ivanpoyda.filmoteca.model`
   Ahí va la `data class Pellicula` completa del HTML (con `id`, `originalTitle`, `runningTime`, `rtScore`, `image`, `movieBanner` y `esPreferida`, además de los campos que ya tienes).
2. Crea `data/PelliculesDeMostra.kt` con:
   `package com.ivanpoyda.filmoteca.data`
   Ahí va la lista `pelliculesDeMostra` del HTML, importando tu modelo:
   `import com.ivanpoyda.filmoteca.model.Pellicula`
3. En `MainActivity.kt`:
   - Borra la `data class Pellicula` reducida de la etapa 4.
   - Borra tu lista local `pellicules`.
   - Importa `com.ivanpoyda.filmoteca.model.Pellicula` y `com.ivanpoyda.filmoteca.data.pelliculesDeMostra`.
   - En el `for`, recorre `pelliculesDeMostra` en vez de `pellicules`.
   - Quita también `import kotlin.toString` si sigue ahí.
4. **Comprobación intermedia 1:** compila y ejecuta. Debe verse igual que en la etapa 4, con las tres tarjetas de texto. Todavía no hay Coil ni lista desplazable; si compila así, el cambio de datos está bien hecho.

## Después sí: etapa 5

- Copia `ic_movie.xml` en `app/src/main/res/drawable/` (está en el zip de iconos que ya tienes).
- En `PelliculaFila`, la tarjeta pasa a un `Row`: icono local a la izquierda con `fillMaxWidth(0.25f)` y `aspectRatio(0.7f)`, `Spacer` de 16 dp y el título a la derecha.
- Comprueba que cada fila reserva el hueco de la imagen y el texto se sigue leyendo.

## Orden que queda hasta el viernes

Etapa 5 icono local → etapa 6 Coil con URL fija (dependencia en `app/build.gradle.kts` + permiso INTERNET en el manifest) → etapa 7 cartel de cada película con `pellicula.image` → tarjeta completa `PelliculaItem` → etapa 8 `LazyColumn` → parte 6.2 de red (HTTP, JSON manual, `LaunchedEffect`).

Si te sale un error al compilar tras el paso intermedio, pégamelo tal cual y lo miramos sobre tu código.
