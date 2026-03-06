package com.example.taream5l2

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.taream5l2.databinding.ActivityMainBinding


class MainActivity : AppCompatActivity() {

    //Iniciar clase Binding
    private lateinit var binding: ActivityMainBinding
    //Inicializar contador de números
    private var contador: Int = 0
    //Como usaré fragmento tengo que inicializarlo
    private lateinit var counterFragment: CountFragment

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        //Inicializamos ViewBinding
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        //Recuperamos el contador si la Activity se recrea
        if (savedInstanceState != null) {
            contador = savedInstanceState.getInt("contador")
        }

        //Creamos el Fragment
        counterFragment = CountFragment()

        //Agregamos el Fragment al layout usando commitNow() para que sea sincrónico
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, counterFragment)
            .commitNow()

        //Inicializamos los TextViews después de agregar el Fragment
        binding.textViewCounter.text = contador.toString()
        counterFragment.actualizarContador(contador)

        //Botón Incrementar
        binding.buttonIncrement.setOnClickListener {
            contador++
            actualizarUI()
        }

        //Botón Decrementar
        binding.buttonDecrement.setOnClickListener {
            contador--
            actualizarUI()
        }
    }

    //Actualiza Activity y Fragment
    private fun actualizarUI() {

        //Guardando lo que el textView tiene
        binding.textViewCounter.text = contador.toString()

        //Actualizar la vista del fragmento
        counterFragment.actualizarContador(contador)
    }

    //Guardo el estado del contador si es que la pantalla se rota o se sale del focus
    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt("contador", contador)
    }
}