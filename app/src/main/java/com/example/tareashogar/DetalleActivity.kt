package com.example.tareashogar


import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.materialswitch.MaterialSwitch
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class DetalleActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detalle)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        //region Variables
        val tarea = intent.getStringExtra("nombre")
        val zona = intent.getStringExtra("zona")
        val categoria = intent.getStringExtra("categoria")
        val frecuencia_dias = intent.getStringExtra("frecuencia_dias")
        val responsable = intent.getStringExtra("responsable")
        val prioridad = intent.getStringExtra("prioridad")
        val veces_realizada = intent.getIntExtra("veces_realizada", 0)
        val ultima_vez_realizada = intent.getStringExtra("ultima_vez_realizada")
        val estado = intent.getStringExtra("estado")

        val txtTarea = findViewById<TextView>(R.id.txtTarea)
        val txtValorZona = findViewById<TextView>(R.id.txtValorZona)
        val txtValorCategoria = findViewById<TextView>(R.id.txtValorCategoria)
        val txtValorFrecuencia = findViewById<TextView>(R.id.txtValorFrecuencia)
        val txtValorResponsable = findViewById<TextView>(R.id.txtValorResponsable)
        val txtValorPrioridad = findViewById<TextView>(R.id.txtValorPrioridad)
        val txtValorVecesRealizada = findViewById<TextView>(R.id.txtValorVecesRealizada)
        val txtUltimaRealizada = findViewById<TextView>(R.id.txtValorUltimaRealizada)
        val txtEstado = findViewById<TextView>(R.id.txtValorEstado)
        val swEstado = findViewById<MaterialSwitch>(R.id.swRealizada)
        //endregion
        //region Asignaciones
        txtTarea.text = tarea
        txtValorZona.text = zona
        txtValorCategoria.text = categoria
        txtValorFrecuencia.text = frecuencia_dias
        txtValorResponsable.text = responsable
        txtValorPrioridad.text = prioridad
        txtValorVecesRealizada.text = veces_realizada.toString()
        txtUltimaRealizada.text = ultima_vez_realizada
        txtEstado.text = estado
        swEstado.isChecked = estado == "Realizada"

        //endregion
    }

    fun btnEliminarOnClick(view: View)
    {
        val id = intent.getStringExtra("id")!!
        val uid = FirebaseAuth.getInstance().currentUser!!.uid
        val db = FirebaseFirestore.getInstance()
        db.collection("usuarios").document(uid).collection("tareas")
            .document(id)
            .delete()
            .addOnCompleteListener(this) { entregado ->
                if (entregado.isSuccessful) {
                    Toast.makeText(this, "Tarea eliminada", Toast.LENGTH_SHORT).show()
                    finish()
                } else {
                    Toast.makeText(this, "No se pudo eliminar: ${entregado.exception?.message}", Toast.LENGTH_LONG).show()
                }
            }
    }
    fun btnListaOnClick(view: View)
    {
        finish()
    }
}