package com.example.tareashogar

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class TareaAdapter(private val tareas: List<Tarea>):
    RecyclerView.Adapter<TareaAdapter.FilaViewHolder>(){
    class FilaViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val txtTitulo: TextView = view.findViewById(R.id.txtTituloFila)
        val txtEstado: TextView = view.findViewById(R.id.txtEstadoFila)
        val txtVecesFila: TextView = view.findViewById(R.id.txtVecesFila)
        val btnMarcarRealizada: Button = view.findViewById(R.id.btnMarcarRealizadaFilaItem)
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

        holder.btnMarcarRealizada.setOnClickListener {
            if(tarea.estado != "Realizada"){
                tarea.veces_realizada = tarea.veces_realizada + 1
                tarea.estado = "Realizada"
            }
            holder.txtEstado.text = tarea.estado
            holder.txtVecesFila.text = "Veces Realizada: ${tarea.veces_realizada}"

            val uid = FirebaseAuth.getInstance().currentUser!!.uid
            val db = FirebaseFirestore.getInstance()
            db.collection("usuarios").document(uid).collection("tareas")
                .document(tarea.id)
                .update("veces_realizada", tarea.veces_realizada)
            db.collection("usuarios").document(uid).collection("tareas")
                .document(tarea.id)
                .update("estado", tarea.estado)
        }

        holder.txtEstado.text = tarea.estado
        holder.txtVecesFila.text = "Veces Realizada: ${tarea.veces_realizada}"

        holder.itemView.setOnClickListener {
            val contexto = holder.itemView.context
            val intent = Intent(contexto, DetalleActivity::class.java)
            intent.putExtra("id", tarea.id)
            intent.putExtra("nombre", tarea.nombre)
            intent.putExtra("zona", tarea.zona)
            intent.putExtra("categoria", tarea.categoria)
            intent.putExtra("frecuencia_dias", tarea.frecuencia_dias)
            intent.putExtra("responsable", tarea.responsable)
            intent.putExtra("prioridad", tarea.prioridad)
            intent.putExtra("veces_realizada", tarea.veces_realizada)
            intent.putExtra("ultima_vez_realizada", tarea.ultima_vez_realizada)
            intent.putExtra("estado", tarea.estado)
            contexto.startActivity(intent)
        }
    }
}