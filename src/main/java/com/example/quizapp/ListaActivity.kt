package com.example.quizapp

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.auth.FirebaseAuth

class ListaActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lista)

        val apuntes = listOf(
            Apunte("Cálculo", "Derivadas básicas", 2),
            Apunte("Programación", "Ciclos for y while", 0),
            Apunte("Base de datos", "Modelo entidad-relación", 1),
            Apunte("Redes", "Modelo OSI", 3),
            Apunte("Inglés técnico", "Present perfect", 0),
            Apunte("Ciberseguridad", "Tipos de malware", 1)
        )

        val rv = findViewById<RecyclerView>(R.id.rvApuntes)
        rv.layoutManager = LinearLayoutManager(this)
        rv.adapter = ApunteAdapter(apuntes) { apunte ->
            val intent = Intent(this, DetalleActivity::class.java)
            intent.putExtra("ramo", apunte.ramo)
            intent.putExtra("titulo", apunte.titulo)
            intent.putExtra("veces", apunte.vecesRepasado)
            startActivity(intent)
        }
    }

    fun irAgregar(view: View) {
        startActivity(Intent(this, AgregarActivity::class.java))
    }

    fun irIa(view: View) {
        startActivity(Intent(this, IaActivity::class.java))
    }

    fun cerrarSesion(view: View) {
        FirebaseAuth.getInstance().signOut()
        startActivity(Intent(this, LoginActivity::class.java))
        finish()
    }
}