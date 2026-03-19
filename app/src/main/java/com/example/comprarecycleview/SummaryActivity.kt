package com.example.comprarecycleview

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.widget.Button
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class SummaryActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_summary)

        val selectedProducts = intent.getParcelableArrayListExtra<Product>("selected_products") ?: arrayListOf()

        val recyclerView: RecyclerView = findViewById(R.id.recyclerViewSummary)
        val buttonConfirm: Button = findViewById(R.id.buttonConfirm)
        val buttonBack: Button = findViewById(R.id.buttonBack)

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = SummaryAdapter(selectedProducts)

        buttonConfirm.setOnClickListener {
            Log.d("SummaryActivity", getString(R.string.confirm_log_msg))
            selectedProducts.forEach {
                Log.d("SummaryActivity", "- ${it.name}: ${it.quantity} unitats")
            }
        }

        buttonBack.setOnClickListener {
            finish()
        }
    }
}
