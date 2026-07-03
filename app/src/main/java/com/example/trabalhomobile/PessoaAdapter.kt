package com.example.trabalhomobile

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class PessoaAdapter(private val lista: List<String>) : RecyclerView.Adapter<PessoaAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val txtNome: TextView = view.findViewById(R.id.txtNomeCard)
        val txtData: TextView = view.findViewById(R.id.txtDataCard)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_pessoa, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val partes = lista[position].split(" | ")
        holder.txtNome.text = partes[0]
        holder.txtData.text = if (partes.size > 1) partes[1] else ""

        holder.itemView.alpha = 0f
        holder.itemView.translationY = 150f
        holder.itemView.animate()
            .alpha(1f)
            .translationY(0f)
            .setDuration(1000)
            .setStartDelay((position * 150).toLong())
    }

    override fun getItemCount() = lista.size
}