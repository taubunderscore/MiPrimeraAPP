package com.catedra.miprimeraapp
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.catedra.miprimeraapp.databinding.ActivityDetalleBinding


class DetalleActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetalleBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // inflo el binding de la segunda pantalla
        binding = ActivityDetalleBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Recuperamos el dato que viene en el "sobre" (Intent) lo que me permite comunicar las activitys
        // Uso la misma clave "NOMBRE_USUARIO" de la MainActivity
        val nombreRecibido = intent.getStringExtra("NOMBRE_USUARIO") ?: "Invitado"

        //  Mostramos el nombre en tu TextView 'textoNombre'
        binding.textoNombre.text = "¡Hola, $nombreRecibido!"

        //  Configuramos el botón 'idvolver' para cerrar esta pantalla
        binding.idvolver.setOnClickListener {
            finish() // Esto destruye la Activity actual y vuelve a la anterior
        }
    }
}