package com.example.planescapadas

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class EstadoPlanes(val datos: List<Plan> = emptyList(), val cargando: Boolean = false, val error: String? = null)

class PlanViewModel(app: Application) : AndroidViewModel(app) {
    private val repo = PlanRepository(AppDatabase.obtener(app))
    private val _estado = MutableStateFlow(EstadoPlanes(cargando = true))
    val estado = _estado.asStateFlow()
    val uid = "demo"
    init { ejecutar { repo.prepararDatos(app) } }
    fun guardar(titulo: String, ciudad: String, favorito: Boolean) {
        ejecutar { repo.guardar(Plan(titulo = titulo, ciudad = ciudad, favorito = favorito, userId = uid)) }
    }
    fun borrarTodos() { ejecutar { repo.borrarTodos(uid) } }
    private fun ejecutar(accion: suspend () -> Unit) {
        _estado.value = _estado.value.copy(cargando = true, error = null)
        viewModelScope.launch {
            try {
                accion()
                _estado.value = EstadoPlanes(datos = repo.listar(uid))
            } catch (e: CancellationException) { throw e }
            catch (e: Exception) {
                _estado.value = EstadoPlanes(error = "No se pudo acceder a los planes")
            }
        }
    }
}
