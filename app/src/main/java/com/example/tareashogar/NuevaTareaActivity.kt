package com.example.tareashogar

import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class NuevaTareaActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_nueva_tarea)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
    fun btnGuardarOnClick(view: View)
    {
        //region Variables
        val edtNombre = findViewById<EditText>(R.id.edtNombreNueva)
        val edtFrecuenciaDias = findViewById<EditText>(R.id.edtFrecuenciaDiasNueva)
        val edtResponsable = findViewById<EditText>(R.id.edtResponsableNueva)
        val spnZona = findViewById<Spinner>(R.id.spnZonaNueva)
        val spnCategoria = findViewById<Spinner>(R.id.spnCategoriaNueva)
        val spnPrioridad = findViewById<Spinner>(R.id.spnPrioridadNueva)

        val nombre = edtNombre.text.toString().trim()
        val frecuencia_dias = edtFrecuenciaDias.text.toString().toIntOrNull()
        val responsable = edtResponsable.text.toString().trim()
        val zona = spnZona.selectedItem.toString()
        val categoria = spnCategoria.selectedItem.toString()
        val prioridad = spnPrioridad.selectedItem.toString()

        val veces_realizada = 0
        val ultima_vez_realizada = "-/-/-"
        val estado = "Pendiente"

        val str_frecuencia_dias = frecuencia_dias.toString()
        //endregion

        //region validaciones locales
        if (nombre.isEmpty()) {
            edtNombre.error = "Escribe el nombre"
            edtNombre.requestFocus()
            return
        }
        if (frecuencia_dias == null) {
            edtFrecuenciaDias.error = "Escribe un número"
            edtFrecuenciaDias.requestFocus()
            return
        }
        if (responsable.isEmpty()) {
            edtResponsable.error = "Escribe el responsable"
            edtResponsable.requestFocus()
            return
        }
        //validar que responsable sea un usuario registrado?
        if (zona=="Selecciona una zona") {
            spnZona.requestFocus()
            return
        }
        if (categoria=="Selecciona una categoría") {
            spnCategoria.requestFocus()
            return
        }
        if (prioridad=="Selecciona una prioridad") {
            spnPrioridad.requestFocus()
            return
        }

        //endregion

        val uid = FirebaseAuth.getInstance().currentUser!!.uid
        val datos = hashMapOf(
            "nombre" to nombre,
            "zona" to zona,
            "categoria" to categoria,
            "frecuencia_dias" to str_frecuencia_dias,
            "responsable" to responsable,
            "prioridad" to prioridad,
            "veces_realizada" to veces_realizada,
            "ultima_vez_realizada" to ultima_vez_realizada,
            "estado" to estado
        )

        val db = FirebaseFirestore.getInstance()
        db.collection("usuarios").document(uid).collection("tareas")
            .add(datos)
            .addOnCompleteListener(this) { entregado ->
                if (entregado.isSuccessful) {
                    Toast.makeText(this, "Tarea guardada", Toast.LENGTH_SHORT).show()
                    finish()
                } else {
                    Toast.makeText(this, "No se pudo guardar: ${entregado.exception?.message}", Toast.LENGTH_LONG).show()
                }
            }
    }

    fun btnCancelarOnClick(view: View)
    {
        finish()
    }
}