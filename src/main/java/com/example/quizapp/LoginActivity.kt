package com.example.quizapp

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.view.View
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth

class LoginActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        auth = FirebaseAuth.getInstance()

        if (auth.currentUser != null) {
            startActivity(Intent(this, ListaActivity::class.java))
            finish()
            return
        }
        setContentView(R.layout.activity_login)
    }

    fun ingresar(view: View) {
        val etCorreo = findViewById<EditText>(R.id.etCorreo)
        val etClave = findViewById<EditText>(R.id.etClave)
        val correo = etCorreo.text.toString().trim()
        val clave = etClave.text.toString()

        if (correo.isEmpty()) {
            etCorreo.error = "Ingresa tu correo"
            etCorreo.requestFocus()
            return
        }
        if (!Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
            etCorreo.error = "El correo no tiene forma de correo"
            etCorreo.requestFocus()
            return
        }
        if (clave.length < 6) {
            etClave.error = "La clave debe tener al menos 6 caracteres"
            etClave.requestFocus()
            return
        }

        auth.signInWithEmailAndPassword(correo, clave)
            .addOnCompleteListener { tarea ->
                if (tarea.isSuccessful) {
                    Toast.makeText(this, "¡Bienvenido!", Toast.LENGTH_SHORT).show()
                    startActivity(Intent(this, ListaActivity::class.java))
                    finish()
                } else {
                    Toast.makeText(this, "Correo o clave incorrectos", Toast.LENGTH_LONG).show()
                }
            }
    }

    fun irRegistro(view: View) {
        startActivity(Intent(this, RegistroActivity::class.java))
    }
}