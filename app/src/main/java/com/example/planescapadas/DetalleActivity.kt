package com.example.planescapadas

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetalleActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalle)
        val titulo = intent.getStringExtra("TITULO") ?: "Sin título"
        val ciudad = intent.getStringExtra("CIUDAD") ?: "Ciudad no disponible"
        findViewById<TextView>(R.id.tvTituloDetalle).text = titulo
        findViewById<TextView>(R.id.tvCiudadDetalle).text = ciudad
        findViewById<Button>(R.id.btnVolver).setOnClickListener { finish() }
    }
}
