package com.example.quizapp

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class ListaActivity : AppCompatActivity() {

    private val apuntes = mutableListOf<Apunte>()
    private lateinit var adaptador: ApunteAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lista)

        adaptador = ApunteAdapter(apuntes) { apunte ->
            val intent = Intent(this, DetalleActivity::class.java)
            intent.putExtra("id", apunte.id)
            intent.putExtra("ramo", apunte.ramo)
            intent.putExtra("titulo", apunte.titulo)
            intent.putExtra("veces", apunte.vecesRepasado)
            startActivity(intent)
        }

        val rv = findViewById<RecyclerView>(R.id.rvApuntes)
        rv.layoutManager = LinearLayoutManager(this)
        rv.adapter = adaptador
    }

    override fun onResume() {
        super.onResume()
        cargarApuntes()
    }

    private fun cargarApuntes() {
        val uid = FirebaseAuth.getInstance().currentUser!!.uid
        FirebaseFirestore.getInstance()
            .collection("usuarios").document(uid)
            .collection("apuntes")
            .orderBy("ramo")
            .get()
            .addOnCompleteListener { tarea ->
                if (tarea.isSuccessful) {
                    apuntes.clear()
                    for (doc in tarea.result) {
                        apuntes.add(
                            Apunte(
                                doc.id,
                                doc.getString("ramo") ?: "",
                                doc.getString("titulo") ?: "",
                                (doc.getLong("vecesRepasado") ?: 0L).toInt()
                            )
                        )
                    }
                    adaptador.notifyDataSetChanged()
                } else {
                    Toast.makeText(this, "No se pudieron cargar los apuntes", Toast.LENGTH_LONG).show()
                }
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