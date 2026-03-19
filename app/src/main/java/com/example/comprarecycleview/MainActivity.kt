package com.example.comprarecycleview

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import java.util.ArrayList

class MainActivity : AppCompatActivity() {

    private lateinit var products: List<Product>
    private lateinit var textViewTotal: TextView
    private lateinit var adapter: ProductAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialize products
        products = listOf(
            Product(1, "Poma", 0.5, android.R.drawable.ic_menu_gallery),
            Product(2, "Plàtan", 0.3, android.R.drawable.ic_menu_gallery),
            Product(3, "Llet", 1.2, android.R.drawable.ic_menu_gallery),
            Product(4, "Pa", 0.8, android.R.drawable.ic_menu_gallery),
            Product(5, "Formatge", 2.5, android.R.drawable.ic_menu_gallery),
            Product(6, "Arròs", 1.0, android.R.drawable.ic_menu_gallery)
        )

        textViewTotal = findViewById(R.id.textViewTotal)
        val recyclerView: RecyclerView = findViewById(R.id.recyclerViewProducts)
        val buttonViewSummary: Button = findViewById(R.id.buttonViewSummary)

        adapter = ProductAdapter(products) {
            updateTotal()
        }

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        updateTotal()

        buttonViewSummary.setOnClickListener {
            val selectedProducts = products.filter { it.quantity > 0 }
            val intent = Intent(this, SummaryActivity::class.java)
            intent.putParcelableArrayListExtra("selected_products", ArrayList(selectedProducts))
            startActivity(intent)
        }
    }

    private fun updateTotal() {
        val total = products.sumOf { it.price * it.quantity }
        textViewTotal.text = getString(R.string.total_price_format, total)
    }
}
