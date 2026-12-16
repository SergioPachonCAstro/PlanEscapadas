package com.example.planescapadas

import android.content.Context
import androidx.room.withTransaction

class PlanRepository(private val db: AppDatabase) {
    private val dao = db.planDao()
    suspend fun prepararDatos(context: Context): Unit = db.withTransaction {
        // La marca evita regenerar los datos al borrar los planes.
        val prefs = context.getSharedPreferences("demo", Context.MODE_PRIVATE)
        if (!prefs.getBoolean("sembrado", false)) {
            if (dao.contar() == 0) {
                val foto = "android.resource://com.example.planescapadas/drawable/foto_sierra"
                dao.insertar(Plan(titulo = "Sendero del pinsapar", ciudad = "Ronda", favorito = true, fotoUrl = foto, userId = "demo"))
                dao.insertar(Plan(titulo = "Visita al museo", ciudad = "Málaga", userId = "demo"))
                dao.insertar(Plan(titulo = "Paseo marítimo", ciudad = "Nerja", favorito = true, userId = "demo"))
                dao.insertar(Plan(titulo = "Plan de otra cuenta", ciudad = "Granada", userId = "otro"))
            }
            prefs.edit().putBoolean("sembrado", true).apply()
        }
    }
    suspend fun listar(uid: String) = dao.listar(uid)
    suspend fun guardar(plan: Plan) = dao.insertar(plan)
    suspend fun borrarTodos(uid: String) = dao.borrarTodos(uid)
}
