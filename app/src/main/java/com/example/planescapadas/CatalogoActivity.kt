package com.example.planescapadas

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.TextView
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.isVisible
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import kotlinx.coroutines.launch

class CatalogoActivity : AppCompatActivity() {
    private val vm: CatalogoViewModel by viewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_catalogo)
        val adaptador = PlanAdapter { Navegacion.abrirDetalle(this, it) }
        val buscar = findViewById<EditText>(R.id.etConsulta)
        val boton = findViewById<Button>(R.id.btnBuscarCatalogo)
        val progreso = findViewById<ProgressBar>(R.id.progresoCatalogo)
        val error = findViewById<TextView>(R.id.tvErrorCatalogo)
        findViewById<RecyclerView>(R.id.rvCatalogo).apply {
            layoutManager = LinearLayoutManager(this@CatalogoActivity)
            adapter = adaptador
        }
        boton.setOnClickListener { vm.buscar(buscar.text.toString().trim()) }
        findViewById<Button>(R.id.btnVolver).setOnClickListener { finish() }
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                vm.estado.collect { estado ->
                    progreso.isVisible = estado.cargando
                    boton.isEnabled = !estado.cargando
                    error.text = estado.error.orEmpty()
                    adaptador.actualizar(estado.datos)
                }
            }
        }
        if (savedInstanceState == null) vm.buscar("")
    }
}
