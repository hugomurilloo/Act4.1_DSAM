package com.example.act41

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SuccessActivity : AppCompatActivity() {
    lateinit var Atras: Button
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_success)

        // RECIBIR EL NOMBRE DE USUARIO I NÚMERO
        val nomUsuari = intent.getStringExtra("Nombre") ?: ""
        val numeroFinal = intent.getStringExtra("Succes") ?: ""

        // MOSTRAR USUARIO
        val textViewNom = findViewById<TextView>(R.id.UsuarioFinal)
        textViewNom.text = "Usuari: $nomUsuari"

        // MOSTRAR NÚMERO
        val numberViewNumero = findViewById<TextView>(R.id.NumeroCorrecto)
        numberViewNumero.text = "Número correcte! Que és: $numeroFinal"

        // ENRERE
        Atras = findViewById(R.id.atras)
        Atras.setOnClickListener{
            finish()
        }
    }
}