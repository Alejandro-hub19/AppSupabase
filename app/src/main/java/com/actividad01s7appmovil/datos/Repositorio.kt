package com.actividad01s7appmovil.datos

import com.actividad01s7appmovil.BuildConfig
import com.actividad01s7appmovil.modelo.Noticia
import com.actividad01s7appmovil.modelo.Revista
import com.actividad01s7appmovil.modelo.Video
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.postgrest.postgrest
import io.github.jan.supabase.postgrest.query.Order

/**
 * Acceso a Supabase (proyecto PRACTICA-S7-APPMOVIL) mediante el SDK oficial de Kotlin.
 * Cada consulta devuelve los últimos [LIMITE] registros en orden descendente.
 */
object Repositorio {

    const val LIMITE = 10L

    private val supabase by lazy {
        createSupabaseClient(
            supabaseUrl = BuildConfig.SUPABASE_URL,
            supabaseKey = BuildConfig.SUPABASE_KEY,
        ) {
            install(Postgrest)
        }
    }

    /** Últimas 10 noticias, de la más reciente a la más antigua. */
    suspend fun noticias(): List<Noticia> =
        supabase.postgrest.from("noticias").select {
            order("fecha_publicacion", Order.DESCENDING)
            order("id", Order.ASCENDING)
            limit(LIMITE)
        }.decodeList()

    /** Últimos 10 videos de resúmenes semanales por fecha de publicación descendente. */
    suspend fun videos(): List<Video> =
        supabase.postgrest.from("videos_youtube").select {
            order("fecha_publicacion", Order.DESCENDING)
            limit(LIMITE)
        }.decodeList()

    /** Últimas 10 ediciones de la Revista Mensual, por año y mes descendente. */
    suspend fun revistas(): List<Revista> =
        supabase.postgrest.from("revistas").select {
            order("anio", Order.DESCENDING)
            order("mes", Order.DESCENDING)
            limit(LIMITE)
        }.decodeList()
}
