package com.example.quizapp

import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class IaActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ia)
    }

    fun generar(view: View) {
        val etTema = findViewById<EditText>(R.id.etTema)
        val tvRespuesta = findViewById<TextView>(R.id.tvRespuesta)
        val tema = etTema.text.toString().trim()

        if (tema.isEmpty()) {
            etTema.error = "Escribe un tema"
            etTema.requestFocus()
            return
        }
        tvRespuesta.text = "Quiz de ejemplo sobre $tema:\n" +
                "1. ¿Qué es $tema?\n" +
                "2. Da un ejemplo de $tema.\n" +
                "3. ¿Para qué sirve $tema?"
    }

    fun cerrar(view: View) {
        finish()
    }
}