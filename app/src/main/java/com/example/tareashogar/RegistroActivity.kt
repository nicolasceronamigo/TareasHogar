package com.example.tareashogar

import android.os.Bundle
import android.util.Patterns
import android.view.View
import android.widget.CheckBox
import android.widget.EditText
import android.widget.RadioGroup
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuthUserCollisionException
import com.google.firebase.auth.UserProfileChangeRequest

class RegistroActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContentView(R.layout.activity_registro)

        // CONFIGURAR MARGENES DE PANTALLA
        ViewCompat.setOnApplyWindowInsetsListener(
            findViewById(R.id.layRegistro)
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
    }

    // REGISTRAR USUARIO
    fun btnRegistrarOnClick(view: View) {

        // CONECTAR COMPONENTES
        val edtNombre =
            findViewById<EditText>(R.id.edtNombre)

        val edtCorreo =
            findViewById<EditText>(R.id.edtCorreo)

        val edtContrasena =
            findViewById<EditText>(R.id.edtContrasena)

        val edtConfirmarContrasena =
            findViewById<EditText>(R.id.edtConfirmarContrasena)

        val rgOrganizacion =
            findViewById<RadioGroup>(R.id.rgOrganizacion)

        val chkTerminos =
            findViewById<CheckBox>(R.id.chkTerminos)

        // LEER CAMPOS
        val nombre = edtNombre.text.toString().trim()
        val correo = edtCorreo.text.toString().trim()
        val contrasena = edtContrasena.text.toString()
        val confirmarContrasena =
            edtConfirmarContrasena.text.toString()

        // VALIDAR NOMBRE
        if (nombre.isEmpty()) {
            edtNombre.error = "Ingresa tu nombre"
            edtNombre.requestFocus()
            return
        }

        // VALIDAR CORREO
        if (correo.isEmpty() ||
            !Patterns.EMAIL_ADDRESS.matcher(correo).matches()
        ) {
            edtCorreo.error = "Ingresa un correo válido"
            edtCorreo.requestFocus()
            return
        }

        // VALIDAR CONTRASEÑA
        if (contrasena.length < 6) {
            edtContrasena.error =
                "La contraseña debe tener al menos 6 caracteres"

            edtContrasena.requestFocus()
            return
        }

        // CONFIRMAR CONTRASEÑA
        if (contrasena != confirmarContrasena) {
            edtConfirmarContrasena.error =
                "Las contraseñas no coinciden"

            edtConfirmarContrasena.requestFocus()
            return
        }

        // VALIDAR ORGANIZACION
        if (rgOrganizacion.checkedRadioButtonId == -1) {
            Toast.makeText(
                this,
                "Selecciona cómo organizas las tareas",
                Toast.LENGTH_SHORT
            ).show()

            return
        }

        // VALIDAR TERMINOS
        if (!chkTerminos.isChecked) {
            Toast.makeText(
                this,
                "Debes aceptar los términos y condiciones",
                Toast.LENGTH_SHORT
            ).show()

            return
        }

        // OBTENER ORGANIZACION SELECCIONADA
        val organizacionSeleccionada =
            when (rgOrganizacion.checkedRadioButtonId) {

                R.id.rbIndividual -> "Individualmente"
                R.id.rbPareja -> "En pareja"
                R.id.rbFamilia -> "En familia"

                else -> ""
            }

        // CREAR CUENTA EN FIREBASE
        val auth = FirebaseAuth.getInstance()

        auth.createUserWithEmailAndPassword(correo, contrasena)
            .addOnCompleteListener(this) { tarea ->

                if (tarea.isSuccessful) {

                    // OBTENER USUARIO REGISTRADO
                    val usuario = auth.currentUser

                    if (usuario != null) {

                        // CONFIGURAR NOMBRE DEL PERFIL
                        val perfil = UserProfileChangeRequest.Builder()
                            .setDisplayName(nombre)
                            .build()

                        // ACTUALIZAR PERFIL EN FIREBASE
                        usuario.updateProfile(perfil)
                            .addOnCompleteListener(this) { actualizacion ->

                                // CERRAR SESION
                                auth.signOut()


                                if (actualizacion.isSuccessful) {

                                    Toast.makeText(
                                        this,
                                        "¡Cuenta creada correctamente!\n" +
                                                "$nombre · $organizacionSeleccionada",
                                        Toast.LENGTH_LONG
                                    ).show()

                                } else {

                                    Toast.makeText(
                                        this,
                                        "Cuenta creada, pero no se pudo guardar el nombre.",
                                        Toast.LENGTH_LONG
                                    ).show()
                                }

                                // VOLVER AL LOGIN
                                finish()
                            }

                    } else {

                        auth.signOut()

                        Toast.makeText(
                            this,
                            "No se pudo recuperar el usuario registrado.",
                            Toast.LENGTH_LONG
                        ).show()

                        finish()
                    }

                } else {

                    // VALIDAR SI EL CORREO YA EXISTE
                    if (tarea.exception is FirebaseAuthUserCollisionException) {

                        edtCorreo.error =
                            "Este correo ya está registrado"

                        edtCorreo.requestFocus()

                    } else {

                        Toast.makeText(
                            this,
                            "No se pudo crear la cuenta. Revisa tu conexión.",
                            Toast.LENGTH_LONG
                        ).show()
                    }
                }
            }
    }

    // VOLVER AL LOGIN
    fun btnIrLoginOnClick(view: View) {
        finish()
    }
}
