package com.example.quizapp

import android.os.Bundle
import android.util.Patterns
import android.view.View
import android.widget.CheckBox
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuthUserCollisionException

class RegistroActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registro)
    }

    fun registrar(view: View) {
        val etNombre = findViewById<EditText>(R.id.etNombre)
        val etCorreo = findViewById<EditText>(R.id.etCorreo)
        val etClave = findViewById<EditText>(R.id.etClave)
        val etClave2 = findViewById<EditText>(R.id.etClave2)
        val rgTipo = findViewById<RadioGroup>(R.id.rgTipo)
        val cbTerminos = findViewById<CheckBox>(R.id.cbTerminos)

        val nombre = etNombre.text.toString().trim()
        val correo = etCorreo.text.toString().trim()
        val clave = etClave.text.toString()
        val clave2 = etClave2.text.toString()

        if (nombre.isEmpty()) {
            etNombre.error = "Ingresa tu nombre"
            etNombre.requestFocus()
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
        if (clave != clave2) {
            etClave2.error = "Las claves no coinciden"
            etClave2.requestFocus()
            return
        }
        if (!cbTerminos.isChecked) {
            Toast.makeText(this, "Debes aceptar los términos", Toast.LENGTH_SHORT).show()
            return
        }

        val opcion = findViewById<RadioButton>(rgTipo.checkedRadioButtonId).text.toString()

        val auth = FirebaseAuth.getInstance()
        auth.createUserWithEmailAndPassword(correo, clave)
            .addOnCompleteListener { tarea ->
                if (tarea.isSuccessful) {
                    auth.signOut()
                    Toast.makeText(this, "Cuenta creada: $nombre ($opcion)", Toast.LENGTH_LONG).show()
                    finish()
                } else if (tarea.exception is FirebaseAuthUserCollisionException) {
                    etCorreo.error = "Ese correo ya tiene una cuenta"
                    etCorreo.requestFocus()
                } else {
                    Toast.makeText(this, "No se pudo registrar. Revisa tu conexión", Toast.LENGTH_LONG).show()
                }
            }
    }

    fun irLogin(view: View) {
        finish()
    }
}