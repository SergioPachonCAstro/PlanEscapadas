package com.example.planescapadas

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.TextView
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.isVisible
import androidx.core.widget.doAfterTextChanged
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    private val vm: PlanViewModel by viewModels()
    private val adapter = PlanAdapter { Navegacion.abrirDetalle(this, it) }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val titulo = findViewById<EditText>(R.id.etTitulo)
        val ciudad = findViewById<EditText>(R.id.etCiudad)
        val favorito = findViewById<CheckBox>(R.id.cbFavorito)
        val buscar = findViewById<EditText>(R.id.etBuscar)
        val guardar = findViewById<Button>(R.id.btnGuardar)
        val borrar = findViewById<Button>(R.id.btnBorrar)
        val error = findViewById<TextView>(R.id.tvError)
        val progreso = findViewById<ProgressBar>(R.id.progreso)
        findViewById<RecyclerView>(R.id.rvPlanes).apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = this@MainActivity.adapter
        }
        guardar.setOnClickListener {
            val t = titulo.text.toString().trim()
            val c = ciudad.text.toString().trim()
            if (!LogicaPlanes.esValido(t, c)) {
                titulo.error = "Revisa el título y la ciudad"
                return@setOnClickListener
            }
            vm.guardar(t, c, favorito.isChecked)
            titulo.text.clear(); ciudad.text.clear(); favorito.isChecked = false
        }
        borrar.setOnClickListener {
            AlertDialog.Builder(this).setTitle("Borrar mis planes")
                .setMessage("¿Quieres borrar los planes del usuario demo?")
                .setPositiveButton("Borrar") { _, _ -> vm.borrarTodos() }
                .setNegativeButton("Cancelar", null).show()
        }
        findViewById<Button>(R.id.btnCatalogo).setOnClickListener {
            startActivity(Intent(this, CatalogoActivity::class.java))
        }
        fun mostrarLista() {
            adapter.actualizar(LogicaPlanes.filtrar(vm.estado.value.datos, buscar.text.toString()))
        }
        buscar.doAfterTextChanged { mostrarLista() }
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                vm.estado.collect { estado ->
                    progreso.isVisible = estado.cargando
                    guardar.isEnabled = !estado.cargando
                    borrar.isEnabled = !estado.cargando
                    error.text = estado.error.orEmpty()
                    mostrarLista()
                }
            }
        }
    }
}
