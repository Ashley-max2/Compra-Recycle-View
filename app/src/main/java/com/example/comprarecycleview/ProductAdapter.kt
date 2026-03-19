package com.example.comprarecycleview

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ProductAdapter(
    private val products: List<Product>,
    private val onQuantityChanged: () -> Unit
) : RecyclerView.Adapter<ProductAdapter.ProductViewHolder>() {

    class ProductViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imageView: ImageView = view.findViewById(R.id.imageViewProduct)
        val textViewName: TextView = view.findViewById(R.id.textViewProductName)
        val textViewPrice: TextView = view.findViewById(R.id.textViewProductPrice)
        val textViewQuantity: TextView = view.findViewById(R.id.textViewQuantity)
        val buttonAdd: ImageButton = view.findViewById(R.id.buttonAdd)
        val buttonRemove: ImageButton = view.findViewById(R.id.buttonRemove)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_product, parent, false)
        return ProductViewHolder(view)
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        val product = products[position]
        holder.textViewName.text = product.name
        holder.textViewPrice.text = String.format("%.2f €", product.price)
        holder.textViewQuantity.text = product.quantity.toString()
        holder.imageView.setImageResource(product.imageResId)

        holder.buttonAdd.setOnClickListener {
            product.quantity++
            holder.textViewQuantity.text = product.quantity.toString()
            onQuantityChanged()
        }

        holder.buttonRemove.setOnClickListener {
            if (product.quantity > 0) {
                product.quantity--
                holder.textViewQuantity.text = product.quantity.toString()
                onQuantityChanged()
            }
        }
    }

    override fun getItemCount() = products.size
}
