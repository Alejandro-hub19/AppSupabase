package com.actividad01s7appmovil

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import com.bumptech.glide.Glide
import com.google.android.material.bottomnavigation.BottomNavigationView
import java.util.Calendar

/**
 * Pantalla principal: cabecera institucional, uno de los tres listados
 * (noticias, videos de resúmenes semanales o revistas mensuales) y menú inferior.
 */
class MainActivity : AppCompatActivity() {

    private companion object {
        const val LOGO_UTEQ = "https://uteq.edu.ec/assets/img/logo-grd_.webp"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // Respeta barra de estado y recortes; el menú inferior gestiona su propio margen
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.raiz)) { v, insets ->
            val barras = insets.getInsets(WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout())
            v.updatePadding(left = barras.left, top = barras.top, right = barras.right)
            insets
        }

        Glide.with(this).load(LOGO_UTEQ).into(findViewById<ImageView>(R.id.imgLogoUteq))
        findViewById<TextView>(R.id.txtPie).text =
            getString(R.string.pie, Calendar.getInstance().get(Calendar.YEAR))

        val menu = findViewById<BottomNavigationView>(R.id.menuInferior)
        menu.setOnItemSelectedListener { item ->
            mostrar(
                when (item.itemId) {
                    R.id.nav_videos -> ListaFragment.VIDEOS
                    R.id.nav_revistas -> ListaFragment.REVISTAS
                    else -> ListaFragment.NOTICIAS
                }
            )
            true
        }
        // Volver a tocar la pestaña activa regresa al inicio de la lista
        menu.setOnItemReselectedListener {
            (supportFragmentManager.fragments.firstOrNull { f -> f.isVisible } as? ListaFragment)
                ?.lista?.smoothScrollToPosition(0)
        }

        if (savedInstanceState == null) mostrar(ListaFragment.NOTICIAS)
    }

    /** Conserva cada fragmento para no volver a consultar Supabase al alternar pestañas. */
    private fun mostrar(tipo: String) {
        val fm = supportFragmentManager
        val tx = fm.beginTransaction().setReorderingAllowed(true)
        fm.fragments.filter { it.tag != tipo }.forEach { tx.hide(it) }
        val destino = fm.findFragmentByTag(tipo)
        if (destino == null) tx.add(R.id.contenedor, ListaFragment.nuevo(tipo), tipo) else tx.show(destino)
        tx.commit()
    }
}
