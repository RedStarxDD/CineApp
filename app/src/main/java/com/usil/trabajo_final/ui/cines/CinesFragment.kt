package com.usil.trabajo_final.ui.cines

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
import com.usil.trabajo_final.database.CineDAO
import com.usil.trabajo_final.database.RetrofitClient
import com.usil.trabajo_final.databinding.FragmentCinesBinding
import com.usil.trabajo_final.model.Cine
import com.usil.trabajo_final.ui.peliculas.AdapterPelicula
import kotlinx.coroutines.launch

class CinesFragment : Fragment() {
    private var _binding: FragmentCinesBinding?=null
    private lateinit var adaptador: AdapterCine
    private lateinit var listaCines: MutableList<Cine>
    private lateinit var objCine: CineDAO

    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val cinesViewModel =
            ViewModelProvider(this).get(CinesViewModel::class.java)

        _binding = FragmentCinesBinding.inflate(inflater, container, false)
        val root: View = binding.root

        listaCines = mutableListOf()
        adaptador= AdapterCine(
            listaCines
        )
        binding.rvCines.layoutManager= LinearLayoutManager(requireContext())
        binding.rvCines.setHasFixedSize(true)
        binding.rvCines.adapter=adaptador

        objCine= CineDAO(requireContext())

        if(InternetChecker.tieneConexionInternet(requireContext())){
            consultarObjeto()
        }else{
            agregarObjetos(objCine.listarObjetos())
        }

        binding.btnActualizarCines.setOnClickListener {
            if(InternetChecker.tieneConexionInternet(requireContext())){
                eliminarTodosLosObjetos()
                consultarObjeto()
            }else{
                Toast.makeText(requireContext(), "No hay conexión a internet", Toast.LENGTH_SHORT).show()
            }
        }

        return root
    }

    private fun consultarObjeto(){
        lifecycleScope.launch {
            try {
                val cines = RetrofitClient.api.listarCines()
                Log.d("tag", cines.toString())
                for (c in cines) {
                    Log.d("tag", c.nombre)
                    subirObjeto(c)
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    private fun subirObjeto(cine: Cine) {
        if(!objCine.consultarPorId(cine.id)){
            if(objCine.registrarObjeto(cine)){
                agregarObjeto(cine)
            }else{
                Log.d("tag", "Error al registrar objeto")
            }
        }else {
            agregarObjeto(cine)
        }
    }

    private fun agregarObjeto(cine: Cine){
        listaCines.add(cine)
        adaptador.notifyItemInserted(listaCines.size - 1)
    }

    private fun agregarObjetos(cine: List<Cine>) {
        val posicionInicial = listaCines.size
        listaCines.addAll(cine)
        adaptador.notifyItemRangeInserted(posicionInicial, cine.size)
    }

    private fun eliminarTodosLosObjetos() {
        listaCines.clear()
        adaptador.notifyDataSetChanged()
    }
}