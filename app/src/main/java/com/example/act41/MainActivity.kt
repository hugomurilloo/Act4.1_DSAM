package com.example.act41

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : AppCompatActivity() {

    lateinit var botoInici: Button
    lateinit var nomUsuariInput: TextInputEditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // INICIALIZAR ELEMENTOS
        botoInici = findViewById(R.id.inicio)
        nomUsuariInput = findViewById(R.id.NombreUsuario)

        // BOTON INICIO
        botoInici.setOnClickListener {
            val nomUsuari = nomUsuariInput.text.toString()

            val intent = Intent(this, StartActivity::class.java)
            intent.putExtra("NOM_USUARI", nomUsuari)
            startActivity(intent)
        }

        // FECHA
        val fechaTextView: TextView = findViewById(R.id.fecha)
        val fechaHoy = Date()
        val formato = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
        val fechaFinal= formato.format(fechaHoy)
        fechaTextView.text = fechaFinal
    }
}