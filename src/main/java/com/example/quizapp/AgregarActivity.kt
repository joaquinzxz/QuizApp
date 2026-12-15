package com.example.quizapp


import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class AgregarActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_agregar)
    }

    fun buscar(view: View) {
        val etBuscar = findViewById<EditText>(R.id.etBuscar)
        val spOpcion = findViewById<Spinner>(R.id.spOpcion)
        val texto = etBuscar.text.toString().trim()

        if (texto.isEmpty()) {
            etBuscar.error = "Escribe qué quieres buscar"
            etBuscar.requestFocus()
            return
        }
        val opcion = spOpcion.selectedItem.toString()
        Toast.makeText(this, "$opcion: $texto", Toast.LENGTH_SHORT).show()
    }

    fun irNuevo(view: View) {
        startActivity(Intent(this, NuevoApunteActivity::class.java))
    }

    fun volver(view: View) {
        finish()
    }
}