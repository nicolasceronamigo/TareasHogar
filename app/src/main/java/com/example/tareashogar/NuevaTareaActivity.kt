package com.example.tareashogar

import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.text.isDigitsOnly
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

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
        val frecuencia_dias = edtFrecuenciaDias.text.toString().trim()
        val responsable = edtResponsable.text.toString().trim()
        val zona = spnZona.selectedItem.toString()
        val categoria = spnCategoria.selectedItem.toString()
        val prioridad = spnPrioridad.selectedItem.toString()

        val veces_realizada = 0
        val ultima_vez_realizada = "-/-/-"
        val estado = "Pendiente"
        //endregion

        //region validaciones locales
        if (nombre.isEmpty()) {
            edtNombre.error = "Escribe el nombre"
            edtNombre.requestFocus()
            return
        }
        if (frecuencia_dias.isEmpty()) {
            edtFrecuenciaDias.error = "Escribe la frecuencia"
            edtFrecuenciaDias.requestFocus()
            return
        }
        if (!frecuencia_dias.isDigitsOnly()) {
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

        Toast.makeText(this, "$nombre, $frecuencia_dias, $responsable, $zona, " +
                "$categoria, $prioridad, $veces_realizada, $ultima_vez_realizada, $estado",
            Toast.LENGTH_SHORT).show()
    }

    fun btnCancelarOnClick(view: View)
    {
        finish()
    }
}