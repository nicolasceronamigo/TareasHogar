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
import com.google.firebase.auth.FirebaseAuth

class ListaActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        setContentView(R.layout.activity_lista)

        ViewCompat.setOnApplyWindowInsetsListener(
            findViewById(R.id.main)
        ) { v, insets ->

            val systemBars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars()
            )

            v.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                systemBars.bottom
            )

            insets
        }

        // TAREAS DE EJEMPLO
        val tareas = listOf(
            Tarea(
                "Barrer", "Patio", "Limpieza",
                "7", "Alguien", "baja", 5,
                "20/11/2026", "Pendiente"
            ),
            Tarea(
                "Lavar loza", "Cocina", "Limpieza",
                "1", "Alguien", "baja", 5,
                "20/11/2026", "Pendiente"
            ),
            Tarea(
                "Aspirar", "Interior", "Limpieza",
                "7", "Alguien", "baja", 5,
                "20/11/2026", "Pendiente"
            )
        )

        // CONFIGURAR LISTA
        val rvTareas = findViewById<RecyclerView>(R.id.rvTareas)

        rvTareas.layoutManager = LinearLayoutManager(this)
        rvTareas.adapter = TareaAdapter(tareas)
    }

    // ABRIR AGREGAR TAREA
    fun btnAgregarOnClick(view: View) {
        val intent = Intent(this, AgregarActivity::class.java)
        startActivity(intent)
    }

    // CERRAR SESION Y VOLVER AL LOGIN
    fun btnLogoutOnClick(view: View) {

        // Cerrar sesión de Firebase
        FirebaseAuth.getInstance().signOut()

        // Abrir pantalla de inicio de sesión
        val intent = Intent(this, MainActivity::class.java)

        // Limpiar historial de navegación
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or
                Intent.FLAG_ACTIVITY_CLEAR_TASK

        startActivity(intent)
    }

    // ABRIR DETALLE
    fun btnDetalleOnClick(view: View) {
        val intent = Intent(this, DetalleActivity::class.java)
        startActivity(intent)
    }

    // ABRIR ASISTENTE IA
    fun btnIAOnClick(view: View) {
        val intent = Intent(this, IAActivity::class.java)
        startActivity(intent)
    }
}
