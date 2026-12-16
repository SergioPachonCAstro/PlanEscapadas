package com.example.planescapadas

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class EstadoCatalogo(val datos: List<Plan> = emptyList(), val cargando: Boolean = false, val error: String? = null)

class CatalogoViewModel : ViewModel() {
    private val repo = CatalogoRepository()
    private val _estado = MutableStateFlow(EstadoCatalogo())
    val estado = _estado.asStateFlow()

    fun buscar(consulta: String) = viewModelScope.launch {
        _estado.value = EstadoCatalogo(cargando = true)
        try {
            val datos = repo.buscar(consulta, "demo")
            _estado.value = EstadoCatalogo(datos = datos)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            _estado.value = EstadoCatalogo(error = "No se pudo cargar el catálogo")
        }
    }
}
