package com.example.comprarecycleview

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class AdaptadorProductos(
    private val lista: List<Producto>,
    private val alCambiar: () -> Unit
) : RecyclerView.Adapter<AdaptadorProductos.ViewHolder>() {

    class ViewHolder(vista: View) : RecyclerView.ViewHolder(vista) {
        val imagen: ImageView = vista.findViewById(R.id.img_producto)
        val nombre: TextView = vista.findViewById(R.id.tv_nombre_producto)
        val precio: TextView = vista.findViewById(R.id.tv_precio_producto)
        val cantidad: TextView = vista.findViewById(R.id.tv_cantidad)
        val btnMas: ImageButton = vista.findViewById(R.id.btn_mas)
        val btnMenos: ImageButton = vista.findViewById(R.id.btn_menos)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val vista = LayoutInflater.from(parent.context).inflate(R.layout.item_producto, parent, false)
        return ViewHolder(vista)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val producto = lista[position]
        holder.nombre.text = producto.nombre
        holder.precio.text = "${producto.precio}€"
        holder.imagen.setImageResource(producto.imagen)
        holder.cantidad.text = producto.cantidad.toString()

        holder.btnMas.setOnClickListener {
            producto.cantidad++
            notifyItemChanged(position)
            alCambiar()
        }

        holder.btnMenos.setOnClickListener {
            if (producto.cantidad > 0) {
                producto.cantidad--
                notifyItemChanged(position)
                alCambiar()
            }
        }
    }

    override fun getItemCount() = lista.size
}
