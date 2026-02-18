package com.usil.trabajo_final.ui.funciones

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.usil.trabajo_final.R
import com.usil.trabajo_final.model.Cine
import com.usil.trabajo_final.model.Funcion
import java.text.SimpleDateFormat
import java.util.Locale

class AdapterFuncion(
    var funcion: MutableList<Funcion>,
) : RecyclerView.Adapter<AdapterFuncion.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val layoutInflater = LayoutInflater.from(parent.context)
        return ViewHolder(layoutInflater.inflate(R.layout.elemento_lista_funciones, parent, false))
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val funcion = funcion[position]
        holder.bind(funcion)
    }

    override fun getItemCount(): Int {
        return funcion.size
    }

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        private val sala = view.findViewById<TextView>(R.id.txtSalaFuncion)
        private val fecha = view.findViewById<TextView>(R.id.txtFechaFuncion)
        private val pelicula = view.findViewById<TextView>(R.id.txtPeliculaFuncion)
        private val cine = view.findViewById<TextView>(R.id.txtCineFuncion)

        fun bind(funcion: Funcion) {
            sala.text = "Sala: ${funcion.sala}"
            fecha.text = "Fecha: ${funcion.fecha}"
            pelicula.text = funcion.pelicula
            cine.text = "Cine: ${funcion.cine}"
        }
    }
}