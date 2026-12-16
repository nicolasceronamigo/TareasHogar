package com.example.tareashogar

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.view.View
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast

import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

import com.google.firebase.FirebaseApp
import com.google.firebase.appcheck.FirebaseAppCheck
import com.google.firebase.appcheck.debug.DebugAppCheckProviderFactory
import com.google.firebase.auth.FirebaseAuth

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // ==========================================
        // CONFIGURAR FIREBASE APP CHECK
        // ==========================================

        FirebaseApp.initializeApp(this)

        // Utilizar proveedor de depuracion
        // solamente durante el desarrollo.
        if (BuildConfig.DEBUG) {

            FirebaseAppCheck.getInstance()
                .installAppCheckProviderFactory(
                    DebugAppCheckProviderFactory.getInstance()
                )
        }

        enableEdgeToEdge()

        setContentView(R.layout.activity_main)

        // ==========================================
        // CONFIGURAR MARGENES DE PANTALLA
        // ==========================================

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

        // ==========================================
        // CONECTAR TEXTO DE REGISTRO
        // ==========================================

        val txtPreguntaRegistro =
            findViewById<TextView>(R.id.txtPreguntaRegistro)

        // NAVEGAR HACIA REGISTRO
        txtPreguntaRegistro.setOnClickListener {

            val intent = Intent(
                this,
                RegistroActivity::class.java
            )

            startActivity(intent)
        }

        // ==========================================
        // VERIFICAR SESION DE FIREBASE
        // ==========================================

        val auth = FirebaseAuth.getInstance()

        if (auth.currentUser != null) {

            val intent = Intent(
                this,
                ListaActivity::class.java
            )

            startActivity(intent)
            finish()
        }
    }

    // ==========================================
    // INICIAR SESION
    // ==========================================

    fun btnIngresarOnClick(view: View) {

        val edtCorreo =
            findViewById<EditText>(R.id.edtCorreo)

        val edtContrasena =
            findViewById<EditText>(R.id.edtContrasena)

        val correo =
            edtCorreo.text.toString().trim()

        val contrasena =
            edtContrasena.text.toString()

        // VALIDACIONES

        if (correo.isEmpty()) {

            edtCorreo.error = "Escribe tu correo"
            edtCorreo.requestFocus()
            return
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {

            edtCorreo.error = "El correo no es válido"
            edtCorreo.requestFocus()
            return
        }

        if (contrasena.length < 6) {

            edtContrasena.error = "Mínimo 6 caracteres"
            edtContrasena.requestFocus()
            return
        }

        // AUTENTICACION FIREBASE

        val auth = FirebaseAuth.getInstance()

        auth.signInWithEmailAndPassword(correo, contrasena)
            .addOnCompleteListener(this) { tarea ->

                if (tarea.isSuccessful) {

                    Toast.makeText(
                        this,
                        "Hola, $correo",
                        Toast.LENGTH_SHORT
                    ).show()

                    val intent = Intent(
                        this,
                        ListaActivity::class.java
                    )

                    startActivity(intent)
                    finish()

                } else {

                    Toast.makeText(
                        this,
                        "Correo o contraseña incorrectos",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
    }

    // ==========================================
    // IR A REGISTRO
    // ==========================================

    fun btnRegistrarOnClick(view: View) {

        val intent = Intent(
            this,
            RegistroActivity::class.java
        )

        startActivity(intent)
    }
}
