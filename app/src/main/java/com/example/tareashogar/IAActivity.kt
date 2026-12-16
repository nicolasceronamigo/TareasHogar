package com.example.tareashogar

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView

import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope

import com.google.firebase.Firebase
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.GenerativeBackend

import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

class IAActivity : AppCompatActivity() {

    private lateinit var edtPreguntaIA: EditText
    private lateinit var txtRespuestaIA: TextView
    private lateinit var btnPreguntarIA: Button

    // CONECTAR CON GEMINI MEDIANTE FIREBASE AI LOGIC
    private val modeloGemini by lazy {
        Firebase.ai(
            backend = GenerativeBackend.googleAI()
        ).generativeModel("gemini-3.8-flash")
    }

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

        // CONECTAR COMPONENTES
        edtPreguntaIA = findViewById(R.id.edtPreguntaIA)

        txtRespuestaIA = findViewById(R.id.txtRespuestaIA)

        btnPreguntarIA = findViewById(R.id.btnPreguntarIA)

        // LIMPIAR RESPUESTA INICIAL
        txtRespuestaIA.text = ""
    }

    // BOTON PREGUNTAR A GEMINI
    fun btnPreguntarIAOnClick(view: View) {

        val pregunta = edtPreguntaIA.text.toString().trim()

        // VALIDAR PREGUNTA VACIA
        if (pregunta.isEmpty()) {

            txtRespuestaIA.text = ""

            edtPreguntaIA.error = "Escribe tu pregunta"

            edtPreguntaIA.requestFocus()

            return
        }

        edtPreguntaIA.error = null

        // DESHABILITAR BOTON MIENTRAS GEMINI RESPONDE
        btnPreguntarIA.isEnabled = false

        btnPreguntarIA.text = "Consultando..."

        txtRespuestaIA.text = "Consultando a Gemini..."

        // CONTEXTO DE LA INTELIGENCIA ARTIFICIAL
        val prompt = """
            Eres el asistente inteligente de TareasHogar,
            una aplicación destinada a organizar las tareas
            domésticas de los usuarios.

            Tu función es ayudar a las personas a:

            - Organizar las tareas del hogar.
            - Crear rutinas de limpieza.
            - Distribuir responsabilidades.
            - Recomendar métodos de organización.
            - Estimar tiempos para realizar actividades.
            - Entregar consejos prácticos para mantener
              el hogar limpio y ordenado.

            Responde siempre en español, utilizando un
            lenguaje sencillo, claro y amigable.

            Entrega respuestas organizadas y fáciles
            de comprender.

            En temas de productos de limpieza, nunca
            recomiendes mezclar productos químicos.

            Pregunta del usuario:
            $pregunta

        """.trimIndent()

        // EJECUTAR CONSULTA ASINCRONA
        lifecycleScope.launch {

            try {

                // ENVIAR PREGUNTA A GEMINI
                val respuesta = modeloGemini.generateContent(prompt)

                // RECUPERAR TEXTO GENERADO
                val textoRespuesta = respuesta.text?.trim()

                // MOSTRAR RESPUESTA
                txtRespuestaIA.text =
                    textoRespuesta?.takeIf { it.isNotBlank() }
                        ?: "Gemini no generó una respuesta."

            } catch (e: CancellationException) {

                throw e

            } catch (e: Exception) {

                Log.e(
                    "IAActivity",
                    "Error al consultar Gemini",
                    e
                )

                txtRespuestaIA.text =
                    "No se pudo obtener una respuesta. " +
                            "Verifica tu conexión y la configuración de Firebase."
            }

            finally {

                // HABILITAR NUEVAMENTE EL BOTON
                btnPreguntarIA.isEnabled = true

                btnPreguntarIA.text = getString(R.string.ia_boton)
            }
        }
    }

    // VOLVER A LISTA
    fun btnListaOnClick(view: View) {

        finish()
    }
}
