package com.example.listado_alumnos

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class AlumnoAdapter(
    private val context: Context,
    private val listAlumnos: MutableList<Alumno> // Cambiado a MutableList
) : RecyclerView.Adapter<AlumnoAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_personas, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = listAlumnos[position]

        // Imagen con Glide
        Glide.with(context).load(item.imagen).into(holder.imgFoto)
        // Textos
        holder.nombre.text = item.nombre
        holder.numCuenta.text = item.cuenta
    }

    override fun getItemCount(): Int = listAlumnos.size

    // Función para agregar un alumno
    fun agregarAlumno(alumno: Alumno) {
        listAlumnos.add(alumno)
        notifyItemInserted(listAlumnos.size - 1)
    }

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgFoto: ImageView = itemView.findViewById(R.id.imgPersona)
        val nombre: TextView = itemView.findViewById(R.id.tvNombre)
        val numCuenta: TextView = itemView.findViewById(R.id.tvCuenta)
    }
}
