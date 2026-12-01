package com.actividad01s7appmovil.modelo

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/** Fila de la tabla public.noticias de Supabase. */
@Serializable
data class Noticia(
    val id: Long,
    val titulo: String? = null,
    val categoria: String? = null,
    @SerialName("fecha_publicacion") val fechaPublicacion: String? = null,
    val url: String? = null,
    val imagen: String? = null,
)

/** Fila de la tabla public.videos_youtube de Supabase (resúmenes semanales). */
@Serializable
data class Video(
    val id: Long,
    val titulo: String? = null,
    @SerialName("fecha_publicacion") val fechaPublicacion: String? = null,
    val url: String? = null,
    val imagen: String? = null,
)

/** Fila de la tabla public.revistas de Supabase. */
@Serializable
data class Revista(
    val id: Long,
    val titulo: String? = null,
    val anio: Int = 0,
    val mes: Int = 0,
    val url: String? = null,
    val imagen: String? = null,
)
