package com.catedra.miprimeraapp

import android.content.Intent // Importante para navegar entre las activitys
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.catedra.miprimeraapp.databinding.ActivityMainBinding // binding me permite manipular el diseño desde kt


class MainActivity : AppCompatActivity() {

    // Declaramos la variable para el binding
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        //  Inflamos el layout
        binding = ActivityMainBinding.inflate(layoutInflater)

        // Establecemos el contenido usando la raíz del binding
        setContentView(binding.root)

        enableEdgeToEdge()

        // Ajuste de márgenes para el contenedor principal
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        //
        // listener botón
        binding.button.setOnClickListener {
            // Capturamos el texto del input
            val nombre = binding.editTextNombre.text.toString()

            if (nombre.isNotBlank()) {
                // Creamos el "mensaje" para ir a la otra pantalla
                val intent = Intent(this, DetalleActivity::class.java)

                // Metemos el nombre en el "sobre" con una clave
                intent.putExtra("NOMBRE_USUARIO", nombre)

                //  la segunda Activity
                startActivity(intent)
            } else {
                // Si está vacío, avisamos al usuario
                binding.editTextNombre.error = "Por favor, ingresá tu nombre"
            }
        }
    }
}