package com.usil.trabajo_final.ui.cines

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.usil.trabajo_final.R
import com.usil.trabajo_final.model.Cine
import com.usil.trabajo_final.model.Pelicula

class AdapterCine(
    var cine: MutableList<Cine>,
) : RecyclerView.Adapter<AdapterCine.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val layoutInflater = LayoutInflater.from(parent.context)
        return ViewHolder(layoutInflater.inflate(R.layout.elemento_lista_cines, parent, false))
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val cine = cine[position]
        holder.bind(cine)
    }

    override fun getItemCount(): Int {
        return cine.size
    }

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        private val nombre = view.findViewById<TextView>(R.id.txtNombreCine)
        private val direccion = view.findViewById<TextView>(R.id.txtDireccionCine)

        fun bind(cine: Cine) {
            nombre.text = cine.nombre
            direccion.text = "Dirección: ${cine.direccion}"
        }
    }
}