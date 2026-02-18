package com.usil.trabajo_final.ui.home

import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import android.provider.ContactsContract.CommonDataKinds.Im
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import com.google.android.material.navigation.NavigationView
import com.usil.trabajo_final.R
import com.usil.trabajo_final.database.RetrofitClient
import com.usil.trabajo_final.databinding.FragmentHomeBinding
import kotlinx.coroutines.launch

class HomeFragment : Fragment() {
    private var _binding: FragmentHomeBinding? = null
    private lateinit var prefs:SharedPreferences

    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val homeViewModel =
            ViewModelProvider(this).get(HomeViewModel::class.java)

        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        val root: View = binding.root

        prefs = requireContext().getSharedPreferences("sesion", Context.MODE_PRIVATE)
        val usuarioGuardado = prefs.getString("usuario", null)

        if (usuarioGuardado != null) {
            prefs.edit().clear().apply()
        }

        binding.btnIngresar.setOnClickListener {
            val usuario = binding.edtCorreo.text
            val contra = binding.edtContra.text

            if (usuario.isNotEmpty() && contra.isNotEmpty()) {
                buscarObjeto(usuario.toString(), contra.toString())
            }else{
                Toast.makeText(requireContext(), "Campos incompletos", Toast.LENGTH_SHORT).show()
            }
        }

        return root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    private fun buscarObjeto(correo:String, contra:String){
        lifecycleScope.launch {
            try {
                val respuesta = RetrofitClient.api.devolverCliente(correo,contra)

                if(respuesta.isSuccessful && respuesta.body()!=null){
                    val cliente=respuesta.body()!!
                    prefs.edit().putString("usuario", cliente.nombre).apply()
                    prefs.edit().putString("correo", cliente.correo).apply()
                    ocultarLogin(cliente.nombre,cliente.correo)
                }else{
                    Toast.makeText(requireContext(), "Usuario no encontrado", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    private fun ocultarLogin(usuario:String, correo: String){
        val header = requireActivity().findViewById<NavigationView>(R.id.nav_view)
        val nombreHeader = header.findViewById<TextView>(R.id.txtNombreHeader)
        val correoHeader = header.findViewById<TextView>(R.id.txtCorreoHeader)
        val imagenHeader = header.findViewById<ImageView>(R.id.imgHeader)

        binding.txtTituloHome.text="Bienvenido"
        binding.edtCorreo.setText("")
        binding.edtContra.setText("")

        binding.edtCorreo.isVisible=false
        binding.edtContra.isVisible=false
        binding.btnIngresar.isVisible=false

        nombreHeader.isVisible=true
        correoHeader.isVisible=true
        imagenHeader.isVisible=true
        nombreHeader.text = usuario
        correoHeader.text = correo
    }
}