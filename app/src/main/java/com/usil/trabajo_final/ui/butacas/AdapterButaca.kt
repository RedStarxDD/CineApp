package com.usil.trabajo_final.ui.butacas

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.usil.trabajo_final.R
import com.usil.trabajo_final.model.Butaca
import com.usil.trabajo_final.model.Funcion

class AdapterButaca(
    var butaca: MutableList<Butaca>,
) : RecyclerView.Adapter<AdapterButaca.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val layoutInflater = LayoutInflater.from(parent.context)
        return ViewHolder(layoutInflater.inflate(R.layout.elemento_lista_butacas, parent, false))
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val butaca = butaca[position]
        holder.bind(butaca)
    }

    override fun getItemCount(): Int {
        return butaca.size
    }

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        private val fila = view.findViewById<TextView>(R.id.txtFilaButacas)
        private val sala = view.findViewById<TextView>(R.id.txtSalaButaca)
        private val fecha = view.findViewById<TextView>(R.id.txtFechaButaca)
        private val pelicula = view.findViewById<TextView>(R.id.txtPeliculaButaca)
        private val cine = view.findViewById<TextView>(R.id.txtCineButaca)

        fun bind(butaca: Butaca) {
            fila.text = "${butaca.fila}${butaca.numero}"
            sala.text = "Sala: ${butaca.sala}"
            fecha.text = "Fecha: ${butaca.fecha}"
            pelicula.text = "Película: ${butaca.pelicula}"
            cine.text = "Cine: ${butaca.cine}"
        }
    }
}