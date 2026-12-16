package com.example.planescapadas

object LogicaPlanes {
    fun esValido(titulo: String, ciudad: String): Boolean {
        return titulo.trim().length >= 3 && ciudad.trim().isNotEmpty()
    }

    fun filtrar(planes: List<Plan>, consulta: String): List<Plan> {
        val q = consulta.trim()
        if (q.isEmpty()) return planes
        return planes.filter { plan ->
            plan.titulo.contains(q, ignoreCase = true) || plan.ciudad.contains(q, ignoreCase = true)
        }
    }
}
