package com.ucsm.seguimiento

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.drawerlayout.widget.DrawerLayout
import com.google.android.material.navigation.NavigationView

class DrawerActividad : AppCompatActivity() {

    private lateinit var drawerLayout: DrawerLayout
    private lateinit var tvContenido: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_drawer)

        drawerLayout = findViewById(R.id.drawerLayout)
        tvContenido  = findViewById(R.id.tvContenido)

        findViewById<Button>(R.id.btnAbrirMenu).setOnClickListener {
            drawerLayout.openDrawer(
                findViewById<NavigationView>(R.id.navigationView)
            )
        }

        findViewById<NavigationView>(R.id.navigationView)
            .setNavigationItemSelectedListener { item ->
                when (item.itemId) {
                    R.id.nav_inicio      -> tvContenido.text = "Estás en: Inicio"
                    R.id.nav_conversion  -> tvContenido.text = "Estás en: Conversión de Monedas"
                    R.id.nav_contacto    -> tvContenido.text = "Estás en: Contacto"
                    R.id.nav_salir       -> finish()
                }
                drawerLayout.closeDrawers()
                true
            }
    }
}