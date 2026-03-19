package com.example.comprarecycleview

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class SummaryAdapter(
    private val products: List<Product>
) : RecyclerView.Adapter<SummaryAdapter.SummaryViewHolder>() {

    class SummaryViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val textViewName: TextView = view.findViewById(R.id.textViewSummaryName)
        val textViewPrice: TextView = view.findViewById(R.id.textViewSummaryPrice)
        val textViewQuantity: TextView = view.findViewById(R.id.textViewSummaryQuantity)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SummaryViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_summary, parent, false)
        return SummaryViewHolder(view)
    }

    override fun onBindViewHolder(holder: SummaryViewHolder, position: Int) {
        val product = products[position]
        holder.textViewName.text = product.name
        holder.textViewPrice.text = String.format("%.2f €", product.price)
        holder.textViewQuantity.text = holder.itemView.context.getString(R.string.units_format, product.quantity)
    }

    override fun getItemCount() = products.size
}
