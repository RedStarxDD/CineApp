package com.usil.trabajo_final.ui.peliculas

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.usil.trabajo_final.R
import com.usil.trabajo_final.model.Pelicula

class AdapterPelicula(
    var peliculas: MutableList<Pelicula>,
) : RecyclerView.Adapter<AdapterPelicula.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val layoutInflater = LayoutInflater.from(parent.context)
        return ViewHolder(layoutInflater.inflate(R.layout.elemento_lista_peliculas, parent, false))
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val pelicula = peliculas[position]
        holder.bind(pelicula)
    }

    override fun getItemCount(): Int {
        return peliculas.size
    }

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        private val imagen = view.findViewById<ImageView>(R.id.imgPelicula)
        private val titulo = view.findViewById<TextView>(R.id.txtTituloPelicula)
        private val genero = view.findViewById<TextView>(R.id.txtGeneroPelicula)
        private val duracion = view.findViewById<TextView>(R.id.txtDuraciónPelicula)

        fun bind(pelicula: Pelicula) {
            imagen.setImageResource(R.drawable.poster)
            titulo.text = pelicula.titulo
            genero.text = "Género: ${pelicula.genero}"
            duracion.text = "Duración: ${pelicula.duracion} minutos"
        }
    }
}