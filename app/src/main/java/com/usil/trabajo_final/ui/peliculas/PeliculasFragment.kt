package com.usil.trabajo_final.ui.peliculas

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.usil.trabajo_final.controller.InternetChecker
import com.usil.trabajo_final.database.PeliculaDAO
import com.usil.trabajo_final.database.RetrofitClient
import com.usil.trabajo_final.databinding.FragmentPeliculasBinding
import com.usil.trabajo_final.model.Pelicula
import kotlinx.coroutines.launch

class PeliculasFragment : Fragment() {
    private var _binding: FragmentPeliculasBinding?=null
    private lateinit var adaptador:AdapterPelicula
    private lateinit var listaPeliculas: MutableList<Pelicula>
    private lateinit var objPelicula:PeliculaDAO


    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val peliculasViewModel =
            ViewModelProvider(this).get(PeliculasViewModel::class.java)

        _binding = FragmentPeliculasBinding.inflate(inflater, container, false)
        val root: View = binding.root

        listaPeliculas = mutableListOf()
        adaptador= AdapterPelicula(
            listaPeliculas,
        )
        binding.rvPeliculas.layoutManager= LinearLayoutManager(requireContext())
        binding.rvPeliculas.setHasFixedSize(true)
        binding.rvPeliculas.adapter=adaptador

        objPelicula= PeliculaDAO(requireContext())

        if(InternetChecker.tieneConexionInternet(requireContext())){
            consultarPeliculas()
        }else{
            agregarPeliculas(objPelicula.listarObjetos())
        }

        binding.btnActualizar.setOnClickListener {
            if(InternetChecker.tieneConexionInternet(requireContext())){
                eliminarTodasLasPeliculas()
                consultarPeliculas()
            }else{
                Toast.makeText(requireContext(), "No hay conexión a internet", Toast.LENGTH_SHORT).show()
            }
        }

        return root
    }

    private fun consultarPeliculas(){
        lifecycleScope.launch {
            try {
                val peliculas = RetrofitClient.api.listarPeliculas()

                for (p in peliculas) {
                    subirPelicula(p)
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    private fun subirPelicula(pelicula:Pelicula) {
        if(!objPelicula.consultarPorId(pelicula.id)){
            if(objPelicula.registrarObjeto(pelicula)){
                agregarPelicula(pelicula)
            }else{
                Log.d("tag", "Error al registrar objeto")
            }
        }else{
            agregarPelicula(pelicula)
        }
    }

    private fun agregarPelicula(pelicula:Pelicula){
        listaPeliculas.add(pelicula)
        adaptador.notifyItemInserted(listaPeliculas.size - 1)
    }

    private fun agregarPeliculas(peliculas: List<Pelicula>) {
        val posicionInicial = listaPeliculas.size
        listaPeliculas.addAll(peliculas)
        adaptador.notifyItemRangeInserted(posicionInicial, peliculas.size)
    }

    private fun eliminarTodasLasPeliculas() {
        listaPeliculas.clear()
        adaptador.notifyDataSetChanged()
    }
}