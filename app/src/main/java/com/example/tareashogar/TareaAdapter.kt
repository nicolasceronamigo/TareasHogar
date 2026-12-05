package com.example.tareashogar

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class TareaAdapter(private val tareas: List<Tarea>):
    RecyclerView.Adapter<TareaAdapter.FilaViewHolder>(){
    class FilaViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val txtTitulo: TextView = view.findViewById(R.id.txtTituloFila)
        val txtEstado: TextView = view.findViewById(R.id.txtEstadoFila)
        val btnDetalle: Button = view.findViewById(R.id.btnDetalle)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FilaViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_tarea, parent, false)
        return FilaViewHolder(view)
    }

    override fun getItemCount(): Int {
        return tareas.size
    }

    override fun onBindViewHolder(holder: FilaViewHolder, position: Int) {
        val tarea = tareas[position]
        holder.txtTitulo.text = tarea.nombre
        holder.txtEstado.text = tarea.estado

        holder.itemView.setOnClickListener {
            val contexto = holder.itemView.context
            val intent = Intent(contexto, DetalleActivity::class.java)
            intent.putExtra("nombre", tarea.nombre)
            intent.putExtra("estado", tarea.estado)
            contexto.startActivity(intent)
        }
    }
}