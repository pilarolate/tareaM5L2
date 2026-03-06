package com.example.taream5l2

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.taream5l2.databinding.FragmentCountBinding

class CountFragment : Fragment() {

    //El fragmento maneja el ciclo de vida de su XML por separado
    //Podría cerrarse la vista del fragmento y el fragmento seguir existiendo
    //Por eso es que uno maneja el Activity y el otro maneja el XML
    private var _binding : FragmentCountBinding? = null
    private val binding get() = _binding!!


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        _binding = FragmentCountBinding.inflate(inflater, container, false)
        return binding.root
    }

    //Función pública para actualizar el contador desde la Activity
    fun actualizarContador (valor: Int){
        if(_binding != null){
            binding.textViewFragmentCounter.text = valor.toString()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

}