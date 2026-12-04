package com.example.tareashogar

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ListaActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_lista)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val tareas = listOf(
            Tarea("Barrer", "Patio", "Limpieza", "7", "Alguien", "baja", 5, "20/11/2026", "Pendiente"),
            Tarea("Lavar loza", "Cocina", "Limpieza", "1", "Alguien", "baja", 5, "20/11/2026", "Pendiente"),
            Tarea("Aspirar", "Interior", "Limpieza", "7", "Alguien", "baja", 5, "20/11/2026", "Pendiente")
        )
        val rvTareas = findViewById<RecyclerView>(R.id.rvTareas)
        rvTareas.layoutManager = LinearLayoutManager(this)
        rvTareas.adapter = TareaAdapter(tareas)
    }
    fun btnAgregarOnClick(view: View)
    {
        val intent = Intent(this, AgregarActivity::class.java)
        startActivity(intent)
    }
    fun btnLogoutOnClick(view: View)
    {
        finish()
    }
    fun btnDetalleOnClick(view: View)
    {
        val intent = Intent(this, DetalleActivity::class.java)
        startActivity(intent)
    }
    fun btnIAOnClick(view: View)
    {
        val intent = Intent(this, IAActivity::class.java)
        startActivity(intent)
    }
}