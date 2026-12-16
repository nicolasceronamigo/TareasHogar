package com.example.tareashogar

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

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

        // CONFIGURAR LISTA
        val rvTareas = findViewById<RecyclerView>(R.id.rvTareas)

        rvTareas.layoutManager = LinearLayoutManager(this)
    }

    override fun onResume() {
        super.onResume()
        cargarTareas()
    }

    fun cargarTareas()
    {
        val uid = FirebaseAuth.getInstance().currentUser!!.uid
        val db = FirebaseFirestore.getInstance()
        db.collection("usuarios").document(uid).collection("tareas")
            .orderBy("nombre")
            .get()
            .addOnCompleteListener(this) { entregado ->
                if (entregado.isSuccessful) {
                    val tareas = mutableListOf<Tarea>()
                    for (documento in entregado.result) {
                        val tarea = Tarea(
                            documento.id,
                            documento.getString("nombre") ?: "",
                            documento.getString("zona") ?: "",
                            documento.getString("categoria") ?: "",
                            documento.getString("frecuencia_dias") ?: "",
                            documento.getString("responsable") ?: "",
                            documento.getString("prioridad") ?: "",
                            (documento.getLong("veces_realizada") ?: 0L).toInt(),
                            documento.getString("ultima_vez_realizada") ?: "",
                            documento.getString("estado") ?: "",
                        )
                        tareas.add(tarea)
                    }
                    val rvTareas = findViewById<RecyclerView>(R.id.rvTareas)
                    rvTareas.adapter = TareaAdapter(tareas)
                } else {
                    Toast.makeText(this, "No se pudo leer: ${entregado.exception?.message}", Toast.LENGTH_LONG).show()
                }
            }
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
    fun btnIAOnClick(view: View)
    {
        val intent = Intent(this, IAActivity::class.java)
        startActivity(intent)
    }
}