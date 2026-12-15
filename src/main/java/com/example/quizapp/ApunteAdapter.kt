package com.example.quizapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class ApunteAdapter(
    private val lista: List<Apunte>,
    private val alTocarFila: (Apunte) -> Unit
) : RecyclerView.Adapter<ApunteAdapter.ApunteViewHolder>() {

    class ApunteViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvRamo: TextView = itemView.findViewById(R.id.tvRamo)
        val tvTitulo: TextView = itemView.findViewById(R.id.tvTitulo)
        val tvVeces: TextView = itemView.findViewById(R.id.tvVeces)
        val btnRepasar: Button = itemView.findViewById(R.id.btnRepasar)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ApunteViewHolder {
        val vista = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_apunte, parent, false)
        return ApunteViewHolder(vista)
    }

    override fun getItemCount(): Int = lista.size

    override fun onBindViewHolder(holder: ApunteViewHolder, position: Int) {
        val apunte = lista[position]
        holder.tvRamo.text = apunte.ramo
        holder.tvTitulo.text = apunte.titulo
        holder.tvVeces.text = "Repasado: ${apunte.vecesRepasado} veces"

        holder.btnRepasar.setOnClickListener {
            apunte.vecesRepasado++
            notifyItemChanged(holder.bindingAdapterPosition)

            val uid = FirebaseAuth.getInstance().currentUser!!.uid
            FirebaseFirestore.getInstance()
                .collection("usuarios").document(uid)
                .collection("apuntes").document(apunte.id)
                .update("vecesRepasado", apunte.vecesRepasado)
                .addOnFailureListener {
                    Toast.makeText(holder.itemView.context, "No se pudo guardar el cambio", Toast.LENGTH_SHORT).show()
                }
        }

        holder.itemView.setOnClickListener {
            alTocarFila(apunte)
        }
    }
}