package com.example.quizapp
import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class NuevoApunteActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_nuevo_apunte)
    }

    fun guardar(view: View) {
        val etRamo = findViewById<EditText>(R.id.etRamo)
        val etTitulo = findViewById<EditText>(R.id.etTitulo)
        val ramo = etRamo.text.toString().trim()
        val titulo = etTitulo.text.toString().trim()

        if (ramo.isEmpty()) {
            etRamo.error = "Ingresa el ramo"
            etRamo.requestFocus()
            return
        }
        if (titulo.isEmpty()) {
            etTitulo.error = "Ingresa el título"
            etTitulo.requestFocus()
            return
        }

        val uid = FirebaseAuth.getInstance().currentUser!!.uid
        val datos = hashMapOf(
            "ramo" to ramo,
            "titulo" to titulo,
            "vecesRepasado" to 0
        )

        FirebaseFirestore.getInstance()
            .collection("usuarios").document(uid)
            .collection("apuntes")
            .add(datos)
            .addOnCompleteListener { tarea ->
                if (tarea.isSuccessful) {
                    Toast.makeText(this, "Apunte guardado", Toast.LENGTH_SHORT).show()
                    finish()
                } else {
                    Toast.makeText(this, "No se pudo guardar: ${tarea.exception?.message}", Toast.LENGTH_LONG).show()
                }
            }
    }

    fun volver(view: View) {
        finish()
    }
}