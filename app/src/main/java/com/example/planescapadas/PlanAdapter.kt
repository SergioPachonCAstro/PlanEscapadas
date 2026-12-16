package com.example.planescapadas

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class PlanAdapter(private val alPulsar: (Plan) -> Unit) : RecyclerView.Adapter<PlanAdapter.Holder>() {
    private var planes: List<Plan> = emptyList()
    class Holder(v: View) : RecyclerView.ViewHolder(v) {
        val titulo = v.findViewById<TextView>(R.id.tvTituloFila)
        val ciudad = v.findViewById<TextView>(R.id.tvCiudadFila)
        val favorito = v.findViewById<TextView>(R.id.tvFavorito)
        val imagen = v.findViewById<ImageView>(R.id.ivFoto)
    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Holder = Holder(
        LayoutInflater.from(parent.context).inflate(R.layout.fila_plan, parent, false)
    )
    override fun getItemCount() = planes.size
    override fun onBindViewHolder(h: Holder, position: Int) {
        val plan = planes[position]
        h.titulo.text = plan.titulo
        h.ciudad.text = plan.ciudad
        h.favorito.visibility = if (plan.favorito) View.VISIBLE else View.GONE
        if (!plan.fotoUrl.isNullOrEmpty()) {
            h.imagen.visibility = View.VISIBLE
            Glide.with(h.imagen).load(plan.fotoUrl).into(h.imagen)
        } else {
            Glide.with(h.imagen).clear(h.imagen)
            h.imagen.visibility = View.GONE
        }
        h.itemView.setOnClickListener { alPulsar(plan) }
    }
    fun actualizar(nuevos: List<Plan>) {
        planes = nuevos
        notifyDataSetChanged()
    }
}
