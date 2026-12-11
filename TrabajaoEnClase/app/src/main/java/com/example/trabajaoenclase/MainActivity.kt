package com.example.trabajaoenclase

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        vincularBotones()

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                systemBars.bottom
            )
            insets
        }
    }

    // Asigna a cada botón la pantalla que abre
    fun vincularBotones() {
        // Iconos circulares
        irAPantalla(R.id.btnHome2, HOME2::class.java)
        irAPantalla(R.id.btnEjercicio4, ejercicio4::class.java)
        irAPantalla(R.id.btnEjercicio5, ejercicio5::class.java)

        // Botones rectangulares
        irAPantalla(R.id.btnPerfil, ejercicio1::class.java)
        irAPantalla(R.id.btnEjercicio2, ejercicio2::class.java)
        irAPantalla(R.id.btnEjercicio3, ejercicio3::class.java)
    }

    fun irAPantalla(idBoton: Int, pantalla: Class<*>) {
        val btn = findViewById<Button>(idBoton)

        btn.setOnClickListener {
            val intent = Intent(this, pantalla)
            startActivity(intent)
        }
    }
}
