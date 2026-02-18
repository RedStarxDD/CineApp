package com.usil.trabajo_final.ui.funciones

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
import com.usil.trabajo_final.database.FuncionDAO
import com.usil.trabajo_final.database.RetrofitClient
import com.usil.trabajo_final.databinding.FragmentFuncionesBinding
import com.usil.trabajo_final.model.Funcion
import kotlinx.coroutines.launch

class FuncionesFragment : Fragment() {
    private var _binding: FragmentFuncionesBinding?=null
    private lateinit var adaptador: AdapterFuncion
    private lateinit var listaFunciones: MutableList<Funcion>
    private lateinit var objFuncion: FuncionDAO

    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val funcionesViewModel =
            ViewModelProvider(this).get(FuncionesViewModel::class.java)

        _binding = FragmentFuncionesBinding.inflate(inflater, container, false)
        val root: View = binding.root

        listaFunciones = mutableListOf()
        adaptador= AdapterFuncion(
            listaFunciones
        )
        binding.rvFunciones.layoutManager= LinearLayoutManager(requireContext())
        binding.rvFunciones.setHasFixedSize(true)
        binding.rvFunciones.adapter=adaptador

        objFuncion= FuncionDAO(requireContext())

        if(InternetChecker.tieneConexionInternet(requireContext())){
            consultarObjeto()
        }else{
            agregarObjetos(objFuncion.listarObjetos())
        }

        binding.btnActualizarFuncion.setOnClickListener {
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
                val funcion = RetrofitClient.api.listarFunciones()
                for (f in funcion) {
                    subirObjeto(f)
                }
            } catch (e: Exception) {
                Log.d("tag", "${e.message}")
            }
        }
    }

    private fun subirObjeto(funcion: Funcion) {
        if(!objFuncion.consultarPorId(funcion.id)) {
            if (objFuncion.registrarObjeto(funcion)) {
                agregarObjeto(funcion)
            } else {
                Log.d("tag", "Error al registrar objeto")
            }
        }else {
            agregarObjeto(funcion)
        }
    }

    private fun agregarObjeto(funcion: Funcion){
        listaFunciones.add(funcion)
        adaptador.notifyItemInserted(listaFunciones.size - 1)
    }

    private fun agregarObjetos(funcion: List<Funcion>) {
        val posicionInicial = listaFunciones.size
        listaFunciones.addAll(funcion)
        adaptador.notifyItemRangeInserted(posicionInicial, funcion.size)
    }

    private fun eliminarTodosLosObjetos() {
        listaFunciones.clear()
        adaptador.notifyDataSetChanged()
    }
}