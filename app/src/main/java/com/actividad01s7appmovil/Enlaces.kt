package com.actividad01s7appmovil

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.graphics.Paint
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.core.net.toUri
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions

/** Utilidades compartidas por los adaptadores: Intents para enlaces y carga de imágenes con Glide. */
object Enlaces {

    /** Abre la URL con un Intent implícito: navegador, YouTube o visor de PDF. */
    fun abrir(contexto: Context, url: String?) {
        if (url.isNullOrBlank()) return
        try {
            contexto.startActivity(Intent(Intent.ACTION_VIEW, url.toUri()))
        } catch (e: ActivityNotFoundException) {
            Toast.makeText(contexto, R.string.sin_navegador, Toast.LENGTH_SHORT).show()
        }
    }

    /** Muestra la URL subrayada (como en el diseño de referencia) y la hace pulsable. */
    fun enlazar(vista: TextView, url: String?) {
        vista.text = url
        vista.paintFlags = vista.paintFlags or Paint.UNDERLINE_TEXT_FLAG
        vista.setOnClickListener { abrir(it.context, url) }
    }

    fun cargarImagen(vista: ImageView, url: String?, titulo: String?) {
        vista.contentDescription = vista.context.getString(R.string.desc_portada, titulo.orEmpty())
        Glide.with(vista)
            .load(url)
            .transition(DrawableTransitionOptions.withCrossFade())
            .into(vista)
    }
}
