package com.example.quizapp

import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class DetalleActivity : AppCompatActivity() {

    private var id: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalle)

        id = intent.getStringExtra("id")
        val ramo = intent.getStringExtra("ramo")
        val titulo = intent.getStringExtra("titulo")
        val veces = intent.getIntExtra("veces", 0)

        findViewById<TextView>(R.id.tvRamo).text = ramo
        findViewById<TextView>(R.id.tvTitulo).text = titulo
        findViewById<TextView>(R.id.tvVeces).text = "Veces repasado: $veces"
    }

    fun eliminar(view: View) {
        val idApunte = id ?: return
        val uid = FirebaseAuth.getInstance().currentUser!!.uid

        FirebaseFirestore.getInstance()
            .collection("usuarios").document(uid)
            .collection("apuntes").document(idApunte)
            .delete()
            .addOnCompleteListener { tarea ->
                if (tarea.isSuccessful) {
                    Toast.makeText(this, "Apunte eliminado", Toast.LENGTH_SHORT).show()
                    finish()
                } else {
                    Toast.makeText(this, "No se pudo eliminar", Toast.LENGTH_LONG).show()
                }
            }
    }

    fun volver(view: View) {
        finish()
    }
}