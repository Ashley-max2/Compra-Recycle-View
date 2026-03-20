package com.example.comprarecycleview

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ActividadResumen : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.actividad_resumen)

        val productos = intent.getSerializableExtra("seleccion") as? ArrayList<Producto> ?: arrayListOf()

        val rvResumen: RecyclerView = findViewById(R.id.rv_resumen)
        val btnConfirmar: Button = findViewById(R.id.btn_confirmar)
        val btnAtras: Button = findViewById(R.id.btn_atras)

        rvResumen.layoutManager = LinearLayoutManager(this)
        rvResumen.adapter = AdaptadorResumen(productos)

        btnConfirmar.setOnClickListener {
            println("--- COMPRA CONFIRMADA ---")
            productos.forEach {
                println("Producto: ${it.nombre} - Unidades: ${it.cantidad}")
            }
            println("--------------------------")
        }

        btnAtras.setOnClickListener {
            finish()
        }
    }
}
