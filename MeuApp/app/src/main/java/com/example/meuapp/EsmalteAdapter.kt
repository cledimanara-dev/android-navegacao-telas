package com.example.meuapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class EsmalteAdapter(
    private val listaEsmaltes: List<Esmalte>
) : RecyclerView.Adapter<EsmalteAdapter.EsmalteViewHolder>() {

    class EsmalteViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgEsmalte: ImageView = itemView.findViewById(R.id.imgEsmalte)
        val imgCheck: ImageView = itemView.findViewById(R.id.imgCheck)
        val txtNome: TextView = itemView.findViewById(R.id.txtNomeEsmalte)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EsmalteViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_esmalte, parent, false)
        return EsmalteViewHolder(view)
    }

    override fun onBindViewHolder(holder: EsmalteViewHolder, position: Int) {
        val esmalte = listaEsmaltes[position]

        holder.txtNome.text = esmalte.nome
        holder.imgEsmalte.setImageResource(esmalte.imagemRes)
        holder.imgCheck.visibility = if (esmalte.selecionado) View.VISIBLE else View.GONE
    }

    override fun getItemCount(): Int = listaEsmaltes.size
}