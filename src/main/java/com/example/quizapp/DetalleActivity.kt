package com.example.quizapp

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetalleActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalle)

        val ramo = intent.getStringExtra("ramo")
        val titulo = intent.getStringExtra("titulo")
        val veces = intent.getIntExtra("veces", 0)

        findViewById<TextView>(R.id.tvRamo).text = ramo
        findViewById<TextView>(R.id.tvTitulo).text = titulo
        findViewById<TextView>(R.id.tvVeces).text = "Veces repasado: $veces"
    }

    fun volver(view: View) {
        finish()
    }
}