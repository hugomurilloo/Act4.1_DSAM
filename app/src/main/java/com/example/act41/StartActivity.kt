package com.example.act41

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText

class StartActivity : AppCompatActivity() {

    lateinit var Atras: Button
    lateinit var RespuestaInput: TextInputEditText
    lateinit var Enviar: Button
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_start)


        // RECIBIR EL NOMBRE DE USUARIO
        val nomUsuari = intent.getStringExtra("NOM_USUARI") ?: ""

        // MOSTRAR USUARIO
        val textViewNom = findViewById<TextView>(R.id.UsuarioSeguna)
        textViewNom.text = "Hola, $nomUsuari"

        // SUCCES O ERROR
        Enviar = findViewById(R.id.enviar)
        RespuestaInput = findViewById(R.id.respuesta)

        Enviar.setOnClickListener {
            val Respuesta = RespuestaInput.text.toString()

            if (Respuesta == "1") {
                val succes = Intent(this, SuccessActivity::class.java)
                succes.putExtra("Nombre", nomUsuari)
                succes.putExtra("Succes", Respuesta)
                startActivity(succes)
            } else {
                val error = Intent(this, ErrorActivity::class.java)
                error.putExtra("Nombre", nomUsuari)
                error.putExtra("Error", Respuesta)
                startActivity(error)
            }
        }
        // ENRERE
        Atras = findViewById(R.id.atrasPrimero)
        Atras.setOnClickListener{
            finish()
        }
    }
}