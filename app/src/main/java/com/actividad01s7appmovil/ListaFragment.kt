package com.actividad01s7appmovil

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ListView
import android.widget.TextView
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout
import com.actividad01s7appmovil.adaptador.AdaptadorBase
import com.actividad01s7appmovil.adaptador.NoticiaAdapter
import com.actividad01s7appmovil.adaptador.RevistaAdapter
import com.actividad01s7appmovil.adaptador.VideoAdapter
import com.actividad01s7appmovil.datos.Repositorio
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

/** Fragmento con un ListView que muestra noticias, videos o revistas según el argumento "tipo". */
class ListaFragment : Fragment() {

    companion object {
        const val NOTICIAS = "noticias"
        const val VIDEOS = "videos"
        const val REVISTAS = "revistas"
        private const val ARG_TIPO = "tipo"

        fun nuevo(tipo: String) = ListaFragment().apply { arguments = bundleOf(ARG_TIPO to tipo) }
    }

    private lateinit var tipo: String
    private lateinit var refresco: SwipeRefreshLayout
    private lateinit var progreso: View
    private lateinit var panelMensaje: View
    private lateinit var txtMensaje: TextView
    lateinit var lista: ListView
        private set

    override fun onCreateView(inflater: LayoutInflater, contenedor: ViewGroup?, estado: Bundle?): View =
        inflater.inflate(R.layout.fragment_lista, contenedor, false)

    override fun onViewCreated(vista: View, estado: Bundle?) {
        tipo = requireArguments().getString(ARG_TIPO, NOTICIAS)
        refresco = vista.findViewById(R.id.refresco)
        progreso = vista.findViewById(R.id.progreso)
        panelMensaje = vista.findViewById(R.id.panelMensaje)
        txtMensaje = vista.findViewById(R.id.txtMensaje)
        lista = vista.findViewById(R.id.lista)

        refresco.setColorSchemeResources(R.color.verde_uteq)
        refresco.setOnRefreshListener { cargar() }
        vista.findViewById<View>(R.id.btnReintentar).setOnClickListener {
            progreso.visibility = View.VISIBLE
            cargar()
        }
        cargar()
    }

    /** Consulta Supabase con el SDK y entrega los datos al adaptador del ListView. */
    private fun cargar() {
        panelMensaje.visibility = View.GONE
        viewLifecycleOwner.lifecycleScope.launch {
            try {
                when (tipo) {
                    VIDEOS -> mostrar(VideoAdapter(requireContext()), Repositorio.videos())
                    REVISTAS -> mostrar(RevistaAdapter(requireContext()), Repositorio.revistas())
                    else -> mostrar(NoticiaAdapter(requireContext()), Repositorio.noticias())
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                mostrarMensaje(getString(R.string.error_carga, e.message ?: e.javaClass.simpleName))
            } finally {
                progreso.visibility = View.GONE
                refresco.isRefreshing = false
            }
        }
    }

    private fun <T> mostrar(adaptador: AdaptadorBase<T, *>, datos: List<T>) {
        adaptador.actualizar(datos)
        lista.adapter = adaptador
        if (datos.isEmpty()) mostrarMensaje(getString(R.string.lista_vacia))
    }

    private fun mostrarMensaje(texto: String) {
        txtMensaje.text = texto
        panelMensaje.visibility = View.VISIBLE
    }
}
