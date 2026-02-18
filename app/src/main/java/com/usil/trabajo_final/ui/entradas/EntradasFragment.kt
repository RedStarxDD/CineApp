package com.usil.trabajo_final.ui.entradas

import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.view.isVisible
import androidx.lifecycle.ViewModelProvider
import com.usil.trabajo_final.databinding.FragmentEntradasBinding

class EntradasFragment : Fragment() {
    private var _binding: FragmentEntradasBinding? = null
    private lateinit var prefs: SharedPreferences

    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val entradasViewModel =
            ViewModelProvider(this).get(EntradasViewModel::class.java)

        _binding = FragmentEntradasBinding.inflate(inflater, container, false)
        val root: View = binding.root

        prefs = requireContext().getSharedPreferences("sesion", Context.MODE_PRIVATE)
        val usuarioGuardado = prefs.getString("usuario", null)

        if (usuarioGuardado != null) {
            binding.imgQR.isVisible=true
        }

        return root
    }
}