package com.actividad01s7appmovil.adaptador

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView
import androidx.annotation.LayoutRes
import com.actividad01s7appmovil.Enlaces
import com.actividad01s7appmovil.R
import com.actividad01s7appmovil.modelo.Noticia
import com.actividad01s7appmovil.modelo.Revista
import com.actividad01s7appmovil.modelo.Video

/**
 * Base de los adaptadores personalizados del ListView: reutiliza la vista
 * (convertView) y guarda las referencias en un ViewHolder dentro del tag.
 */
abstract class AdaptadorBase<T, VH>(
    private val contexto: Context,
    @LayoutRes private val diseno: Int,
) : BaseAdapter() {

    private val datos = mutableListOf<T>()

    fun actualizar(nuevos: List<T>) {
        datos.clear()
        datos.addAll(nuevos)
        notifyDataSetChanged()
    }

    override fun getCount() = datos.size
    override fun getItem(posicion: Int): T = datos[posicion]
    override fun getItemId(posicion: Int) = posicion.toLong()

    protected abstract fun crearHolder(vista: View): VH
    protected abstract fun pintar(holder: VH, item: T)

    @Suppress("UNCHECKED_CAST")
    override fun getView(posicion: Int, convertView: View?, padre: ViewGroup): View {
        val vista = convertView ?: LayoutInflater.from(contexto).inflate(diseno, padre, false).also {
            it.tag = crearHolder(it)
        }
        pintar(vista.tag as VH, getItem(posicion))
        return vista
    }
}

/** Adaptador del listado de noticias. */
class NoticiaAdapter(contexto: Context) :
    AdaptadorBase<Noticia, NoticiaAdapter.Holder>(contexto, R.layout.item_noticia) {

    class Holder(v: View) {
        val categoria: TextView = v.findViewById(R.id.txtCategoria)
        val titulo: TextView = v.findViewById(R.id.txtTitulo)
        val portada: ImageView = v.findViewById(R.id.imgPortada)
        val fecha: TextView = v.findViewById(R.id.txtFecha)
        val enlace: TextView = v.findViewById(R.id.txtEnlace)
    }

    override fun crearHolder(vista: View) = Holder(vista)

    override fun pintar(holder: Holder, item: Noticia) {
        val ctx = holder.titulo.context
        val titulo = item.titulo?.trim().orEmpty()
        holder.categoria.text = item.categoria
        holder.titulo.text = titulo
        holder.fecha.text = ctx.getString(R.string.publicada_el, item.fechaPublicacion ?: ctx.getString(R.string.sin_fecha))
        Enlaces.enlazar(holder.enlace, item.url)
        Enlaces.cargarImagen(holder.portada, item.imagen, titulo)
        holder.portada.setOnClickListener { Enlaces.abrir(it.context, item.url) }
    }
}

/** Adaptador del listado de videos de resúmenes semanales. */
class VideoAdapter(contexto: Context) :
    AdaptadorBase<Video, VideoAdapter.Holder>(contexto, R.layout.item_video) {

    class Holder(v: View) {
        val titulo: TextView = v.findViewById(R.id.txtTitulo)
        val portada: ImageView = v.findViewById(R.id.imgPortada)
        val fecha: TextView = v.findViewById(R.id.txtFecha)
        val enlace: TextView = v.findViewById(R.id.txtEnlace)
    }

    override fun crearHolder(vista: View) = Holder(vista)

    override fun pintar(holder: Holder, item: Video) {
        val ctx = holder.titulo.context
        holder.titulo.text = item.titulo
        holder.fecha.text = ctx.getString(R.string.publicado_el, item.fechaPublicacion ?: ctx.getString(R.string.sin_fecha))
        Enlaces.enlazar(holder.enlace, item.url)
        Enlaces.cargarImagen(holder.portada, item.imagen, item.titulo)
        // El enlace o la portada abren el video en YouTube o en el navegador
        holder.portada.setOnClickListener { Enlaces.abrir(it.context, item.url) }
    }
}

/** Adaptador del listado de revistas: portada a la izquierda, datos a la derecha. */
class RevistaAdapter(contexto: Context) :
    AdaptadorBase<Revista, RevistaAdapter.Holder>(contexto, R.layout.item_revista) {

    class Holder(v: View) {
        val portada: ImageView = v.findViewById(R.id.imgPortada)
        val titulo: TextView = v.findViewById(R.id.txtTitulo)
        val anioMes: TextView = v.findViewById(R.id.txtAnioMes)
        val enlace: TextView = v.findViewById(R.id.txtEnlace)
    }

    override fun crearHolder(vista: View) = Holder(vista)

    override fun pintar(holder: Holder, item: Revista) {
        val ctx = holder.titulo.context
        holder.titulo.text = item.titulo
        holder.anioMes.text = ctx.getString(R.string.anio_mes, item.anio, item.mes)
        Enlaces.enlazar(holder.enlace, item.url)
        Enlaces.cargarImagen(holder.portada, item.imagen, "${item.titulo} ${item.anio}-${item.mes}")
        holder.portada.setOnClickListener { Enlaces.abrir(it.context, item.url) }
    }
}
