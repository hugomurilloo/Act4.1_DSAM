package com.example.act41

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ErrorActivity : AppCompatActivity() {
    lateinit var Atras: Button
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_error)

        // RECIBIR EL NOMBRE DE USUARIO I NÚMERO
        val nomUsuari = intent.getStringExtra("Nombre") ?: ""
        val numeroFinal = intent.getStringExtra("Error") ?: ""


        // MOSTRAR USUARIO
        val textViewNom = findViewById<TextView>(R.id.UsuarioFinalError)
        textViewNom.text = "Usuari: $nomUsuari"

        // MOSTRAR NÚMERO
        val numberViewNumero = findViewById<TextView>(R.id.NumeroCorrectoError)
        numberViewNumero.text = "Número incorrecte! El número correcte era: 1. El teu és: $numeroFinal"

        // ENRERE
        Atras = findViewById(R.id.atras)
        Atras.setOnClickListener{
            finish()
        }
    }
}