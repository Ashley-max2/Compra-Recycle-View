package com.example.comprarecycleview

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ActividadPrincipal : AppCompatActivity() {

    private lateinit var listaProductos: List<Producto>
    private lateinit var textoTotal: TextView
    private lateinit var adaptador: AdaptadorProductos

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.actividad_principal)

        inicializarProductos()

        textoTotal = findViewById(R.id.tv_total)
        val rvProductos: RecyclerView = findViewById(R.id.rv_productos)
        val btnResumen: Button = findViewById(R.id.btn_resumen)

        adaptador = AdaptadorProductos(listaProductos) {
            actualizarTotal()
        }

        rvProductos.layoutManager = LinearLayoutManager(this)
        rvProductos.adapter = adaptador

        actualizarTotal()

        btnResumen.setOnClickListener {
            val productosSeleccionados = ArrayList(listaProductos.filter { it.cantidad > 0 })
            val intent = Intent(this, ActividadResumen::class.java)
            intent.putExtra("seleccion", productosSeleccionados)
            startActivity(intent)
        }
    }

    private fun inicializarProductos() {
        listaProductos = listOf(
            Producto("Hamburguesa", 5.50, R.drawable.burger),
            Producto("Coco", 2.00, R.drawable.coco),
            Producto("Croissant", 1.20, R.drawable.croisant),
            Producto("Donut", 1.00, R.drawable.donut),
            Producto("Fresa", 3.50, R.drawable.fresa),
            Producto("Helado", 2.50, R.drawable.helado),
            Producto("Manzana", 0.80, R.drawable.manzana),
            Producto("Patatas", 1.50, R.drawable.patatas),
            Producto("Pizza", 8.00, R.drawable.pizza),
            Producto("Piña", 3.00, R.drawable.pina),
            Producto("Sandía", 4.00, R.drawable.sandia)
        )
    }

    private fun actualizarTotal() {
        val total = listaProductos.sumOf { it.precio * it.cantidad }
        textoTotal.text = String.format("%.2f€", total)
    }
}
