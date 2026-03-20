package com.example.comprarecycleview

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class AdaptadorResumen(
    private val lista: List<Producto>
) : RecyclerView.Adapter<AdaptadorResumen.ViewHolder>() {

    class ViewHolder(vista: View) : RecyclerView.ViewHolder(vista) {
        val imagen: ImageView = vista.findViewById(R.id.img_resumen)
        val nombre: TextView = vista.findViewById(R.id.tv_nombre_resumen)
        val cantidad: TextView = vista.findViewById(R.id.tv_cantidad_resumen)
        val subtotal: TextView = vista.findViewById(R.id.tv_subtotal_resumen)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val vista = LayoutInflater.from(parent.context).inflate(R.layout.item_resumen, parent, false)
        return ViewHolder(vista)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val producto = lista[position]
        holder.nombre.text = producto.nombre
        holder.cantidad.text = "Cantidad: ${producto.cantidad}"
        holder.imagen.setImageResource(producto.imagen)
        holder.subtotal.text = String.format("%.2f€", producto.precio * producto.cantidad)
    }

    override fun getItemCount() = lista.size
}
