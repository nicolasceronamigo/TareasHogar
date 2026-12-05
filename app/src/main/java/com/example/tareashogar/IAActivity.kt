package com.example.tareashogar

import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class IAActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContentView(R.layout.activity_ia)

        // CONFIGURAR MARGENES DE PANTALLA
        ViewCompat.setOnApplyWindowInsetsListener(
            findViewById(R.id.pantallaIA)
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

        // CONECTAR AREA DE RESPUESTA
        val txtRespuestaIA =
            findViewById<TextView>(R.id.txtRespuestaIA)

        // LIMPIAR RESPUESTA INICIAL
        txtRespuestaIA.text = ""
    }

    // BOTON PREGUNTAR A LA IA
    fun btnPreguntarIAOnClick(view: View) {

        val edtPreguntaIA =
            findViewById<EditText>(R.id.edtPreguntaIA)

        val txtRespuestaIA =
            findViewById<TextView>(R.id.txtRespuestaIA)

        val pregunta =
            edtPreguntaIA.text.toString().trim()

        // VALIDAR PREGUNTA VACIA
        if (pregunta.isEmpty()) {

            txtRespuestaIA.text = ""

            edtPreguntaIA.error =
                "Escribe tu pregunta"

            edtPreguntaIA.requestFocus()

            return
        }

        edtPreguntaIA.error = null

        // MOSTRAR RESPUESTA DE EJEMPLO
        txtRespuestaIA.text =
            getString(R.string.ia_respuesta_ejemplo)
    }

    // VOLVER A LISTA
    fun btnListaOnClick(view: View) {
        finish()
    }
}
