package com.example.tareashogar

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.RadioGroup
import android.widget.Spinner
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.materialswitch.MaterialSwitch

class AgregarActivity : AppCompatActivity() {

    private lateinit var spnTarea: Spinner
    private lateinit var edtTareaPersonalizada: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        setContentView(R.layout.activity_agregar)

        // CONFIGURAR MARGENES DE PANTALLA
        ViewCompat.setOnApplyWindowInsetsListener(
            findViewById(R.id.layAgregar)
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
        val spnCategoria =
            findViewById<Spinner>(R.id.spnCategoria)

        spnTarea =
            findViewById(R.id.spnTarea)

        edtTareaPersonalizada =
            findViewById(R.id.edtTareaPersonalizada)

        // SELECCIONAR TAREA SUGERIDA
        spnTarea.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {

                override fun onItemSelected(
                    parent: AdapterView<*>?,
                    view: View?,
                    position: Int,
                    id: Long
                ) {
                    if (position > 0) {
                        edtTareaPersonalizada.text.clear()
                        edtTareaPersonalizada.error = null
                    }
                }

                override fun onNothingSelected(
                    parent: AdapterView<*>?
                ) = Unit
            }

        // ACTUALIZAR TAREAS SEGUN CATEGORIA
        spnCategoria.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {

                override fun onItemSelected(
                    parent: AdapterView<*>?,
                    view: View?,
                    position: Int,
                    id: Long
                ) {
                    cargarTareas(
                        spnCategoria.selectedItem.toString()
                    )
                }

                override fun onNothingSelected(
                    parent: AdapterView<*>?
                ) = Unit
            }

        // CARGAR OPCIONES INICIALES
        cargarTareas(
            spnCategoria.selectedItem.toString()
        )
    }

    // BUSCAR TAREA
    fun btnBuscarTareaOnClick(view: View) {

        val spnCategoria =
            findViewById<Spinner>(R.id.spnCategoria)

        val textoBusqueda =
            edtTareaPersonalizada.text.toString().trim()

        // VALIDAR CAMPO VACIO
        if (textoBusqueda.isEmpty()) {

            edtTareaPersonalizada.error =
                "Escribe qué tarea deseas buscar"

            edtTareaPersonalizada.requestFocus()

            return
        }

        // VALIDAR CATEGORIA
        if (spnCategoria.selectedItemPosition == 0) {

            Toast.makeText(
                this,
                "Selecciona una categoría antes de buscar",
                Toast.LENGTH_SHORT
            ).show()

            return
        }

        // OBTENER OPCION DEL SPINNER
        val categoria =
            spnCategoria.selectedItem.toString()

        // FILTRAR SUGERENCIAS
        val resultados =
            cargarTareas(categoria, textoBusqueda)

        // OBTENER PRIMERA OPCION ENCONTRADA
        val opcionSpinner = if (resultados > 0) {

            spnTarea.adapter.getItem(1).toString()

        } else {

            "Sin coincidencias"
        }

        // MOSTRAR RESULTADO
        val mensaje =
            "Cat.: $categoria | Sug.: $opcionSpinner\n" +
                    "Buscado: $textoBusqueda"

        Toast.makeText(
            this,
            mensaje,
            Toast.LENGTH_LONG
        ).show()
    }

    // GUARDAR TAREA
    fun btnGuardarTareaOnClick(view: View) {

        // CONECTAR COMPONENTES
        val spnZona =
            findViewById<Spinner>(R.id.spnZona)

        val edtNuevaZona =
            findViewById<EditText>(R.id.edtNuevaZona)

        val spnCategoria =
            findViewById<Spinner>(R.id.spnCategoria)

        val edtFrecuenciaCantidad =
            findViewById<EditText>(R.id.edtFrecuenciaCantidad)

        val spnUnidadFrecuencia =
            findViewById<Spinner>(R.id.spnUnidadFrecuencia)

        val spnResponsable =
            findViewById<Spinner>(R.id.spnResponsable)

        val swRecordatorio =
            findViewById<MaterialSwitch>(R.id.swRecordatorio)

        val rgPrioridad =
            findViewById<RadioGroup>(R.id.rgPrioridad)

        // LEER CAMPOS
        val zonaSeleccionada =
            spnZona.selectedItem.toString()

        val nuevaZona =
            edtNuevaZona.text.toString().trim()

        val categoriaSeleccionada =
            spnCategoria.selectedItem.toString()

        val tareaSeleccionada =
            spnTarea.selectedItem.toString()

        val tareaPersonalizada =
            edtTareaPersonalizada.text.toString().trim()

        val frecuenciaCantidad =
            edtFrecuenciaCantidad.text.toString().trim()

        val unidadFrecuencia =
            spnUnidadFrecuencia.selectedItem.toString()

        val responsableSeleccionado =
            spnResponsable.selectedItem.toString()

        val recordatorioActivo =
            swRecordatorio.isChecked

        // VALIDAR ZONA
        if (spnZona.selectedItemPosition == 0) {

            Toast.makeText(
                this,
                "Selecciona una zona",
                Toast.LENGTH_SHORT
            ).show()

            return
        }

        if (
            zonaSeleccionada == "Otro espacio" &&
            nuevaZona.isEmpty()
        ) {

            edtNuevaZona.error =
                "Escribe una nueva zona"

            edtNuevaZona.requestFocus()

            return
        }

        // VALIDAR CATEGORIA
        if (spnCategoria.selectedItemPosition == 0) {

            Toast.makeText(
                this,
                "Selecciona una categoría",
                Toast.LENGTH_SHORT
            ).show()

            return
        }

        // VALIDAR TAREA
        if (
            spnTarea.selectedItemPosition == 0 &&
            tareaPersonalizada.isEmpty()
        ) {

            edtTareaPersonalizada.error =
                "Selecciona o escribe una tarea"

            edtTareaPersonalizada.requestFocus()

            return
        }

        // VALIDAR FRECUENCIA
        if (frecuenciaCantidad.isEmpty()) {

            edtFrecuenciaCantidad.error =
                "Ingresa una frecuencia"

            edtFrecuenciaCantidad.requestFocus()

            return
        }

        val cantidad =
            frecuenciaCantidad.toIntOrNull()

        if (cantidad == null || cantidad <= 0) {

            edtFrecuenciaCantidad.error =
                "Ingresa un número válido"

            edtFrecuenciaCantidad.requestFocus()

            return
        }

        // VALIDAR PRIORIDAD
        if (rgPrioridad.checkedRadioButtonId == -1) {

            Toast.makeText(
                this,
                "Selecciona una prioridad",
                Toast.LENGTH_SHORT
            ).show()

            return
        }

        // OBTENER PRIORIDAD
        val prioridadSeleccionada =
            when (rgPrioridad.checkedRadioButtonId) {

                R.id.rbPrioridadBaja -> "Baja"
                R.id.rbPrioridadMedia -> "Media"
                R.id.rbPrioridadAlta -> "Alta"

                else -> ""
            }

        // DETERMINAR ZONA FINAL
        val zonaFinal =
            if (zonaSeleccionada == "Otro espacio") {
                nuevaZona
            } else {
                zonaSeleccionada
            }

        // DETERMINAR TAREA FINAL
        val tareaFinal =
            if (tareaPersonalizada.isNotEmpty()) {
                tareaPersonalizada
            } else {
                tareaSeleccionada
            }

        // CONSTRUIR RESUMEN
        val resumen =
            "Zona: $zonaFinal\n" +
                    "Categoría: $categoriaSeleccionada\n" +
                    "Tarea: $tareaFinal\n" +
                    "Frecuencia: $cantidad $unidadFrecuencia\n" +
                    "Responsable: $responsableSeleccionado\n" +
                    "Prioridad: $prioridadSeleccionada\n" +
                    "Recordatorio: ${if (recordatorioActivo) "Sí" else "No"}\n\n" +
                    "Los datos fueron validados correctamente.\n" +
                    "Esta versión todavía no almacena la tarea."

        // MOSTRAR RESULTADO
        AlertDialog.Builder(this)
            .setTitle("Tarea validada correctamente")
            .setMessage(resumen)
            .setPositiveButton("Entendido", null)
            .show()
    }

    // CANCELAR Y VOLVER A LISTA
    fun btnCancelarAgregarOnClick(view: View) {
        finish()
    }

    fun btnNuevaOnClick(view: View)
    {
        val intent = Intent(this, NuevaTareaActivity::class.java)
        startActivity(intent)
        finish()
    }

    // CARGAR Y FILTRAR TAREAS
    private fun cargarTareas(
        categoria: String,
        filtro: String = ""
    ): Int {

        // SUGERENCIAS POR CATEGORIA
        val sugerencias = when (categoria) {

            "Limpieza" -> listOf(
                "Barrer",
                "Trapear",
                "Limpiar polvo",
                "Fregar",
                "Limpiar baño"
            )

            "Cocina" -> listOf(
                "Lavar platos",
                "Limpiar encimera",
                "Limpiar cocina",
                "Ordenar despensa"
            )

            "Organización" -> listOf(
                "Ordenar habitación",
                "Organizar armario",
                "Ordenar objetos"
            )

            "Lavandería" -> listOf(
                "Lavar ropa",
                "Tender ropa",
                "Doblar ropa",
                "Planchar ropa"
            )

            "Mantenimiento" -> listOf(
                "Limpiar filtros",
                "Revisar grifos",
                "Cambiar ampolleta",
                "Revisar instalaciones"
            )

            else -> emptyList()
        }

        // FILTRAR RESULTADOS
        val resultados = if (filtro.isBlank()) {

            sugerencias

        } else {

            sugerencias.filter {
                it.contains(
                    filtro.trim(),
                    ignoreCase = true
                )
            }
        }

        // CREAR OPCIONES DEL SPINNER
        val opciones = mutableListOf(
            "Selecciona una tarea"
        )

        opciones.addAll(resultados)

        // CREAR ADAPTADOR
        val adaptador = ArrayAdapter<String>(
            this,
            android.R.layout.simple_spinner_item,
            opciones
        )

        adaptador.setDropDownViewResource(
            android.R.layout.simple_spinner_dropdown_item
        )

        // ACTUALIZAR SPINNER
        spnTarea.adapter = adaptador
        spnTarea.setSelection(0)

        return resultados.size
    }
}
