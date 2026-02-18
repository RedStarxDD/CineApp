package com.usil.trabajo_final.ui.butacas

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
import com.usil.trabajo_final.database.ButacaDAO
import com.usil.trabajo_final.database.RetrofitClient
import com.usil.trabajo_final.databinding.FragmentButacasBinding
import com.usil.trabajo_final.model.Butaca
import kotlinx.coroutines.launch

class ButacasFragment : Fragment() {
    private var _binding: FragmentButacasBinding?=null
    private lateinit var adaptador: AdapterButaca
    private lateinit var listaButacas: MutableList<Butaca>
    private lateinit var objButaca: ButacaDAO

    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val butacasViewModel =
            ViewModelProvider(this).get(ButacasViewModel::class.java)

        _binding = FragmentButacasBinding.inflate(inflater, container, false)
        val root: View = binding.root

        listaButacas = mutableListOf()
        adaptador= AdapterButaca(
            listaButacas
        )
        binding.rvButacas.layoutManager= LinearLayoutManager(requireContext())
        binding.rvButacas.setHasFixedSize(true)
        binding.rvButacas.adapter=adaptador

        objButaca= ButacaDAO(requireContext())

        if(InternetChecker.tieneConexionInternet(requireContext())){
            consultarObjeto()
        }else{
            agregarObjetos(objButaca.listarObjetos())
        }

        binding.btnActualizarButaca.setOnClickListener {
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
                val butaca = RetrofitClient.api.listarButacas()
                for (b in butaca) {
                    subirObjeto(b)
                }
            } catch (e: Exception) {
                Log.d("tag", "${e.message}")
            }
        }
    }

    private fun subirObjeto(butaca: Butaca) {
        if(!objButaca.consultarPorId(butaca.id)) {
            if (objButaca.registrarObjeto(butaca)) {
                agregarObjeto(butaca)
            } else {
                Log.d("tag", "Error al registrar objeto")
            }
        }else {
            agregarObjeto(butaca)
        }
    }

    private fun agregarObjeto(butaca: Butaca){
        listaButacas.add(butaca)
        adaptador.notifyItemInserted(listaButacas.size - 1)
    }

    private fun agregarObjetos(butaca: List<Butaca>) {
        val posicionInicial = listaButacas.size
        listaButacas.addAll(butaca)
        adaptador.notifyItemRangeInserted(posicionInicial, butaca.size)
    }

    private fun eliminarTodosLosObjetos() {
        listaButacas.clear()
        adaptador.notifyDataSetChanged()
    }
}