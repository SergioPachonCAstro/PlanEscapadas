package com.example.planescapadas

import okhttp3.Interceptor
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Protocol
import okhttp3.Response
import okhttp3.ResponseBody.Companion.toResponseBody
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query
import com.google.gson.Gson

// API de prueba determinista: Retrofit procesa JSON real sin depender de un servidor externo.
data class PlanDto(val id: Int, val title: String, val city: String, val image: String?)
interface CatalogoApi {
    @GET("planes")
    suspend fun buscar(@Query("q") consulta: String): List<PlanDto>
}

object CatalogoServicio {
    private val foto = "android.resource://com.example.planescapadas/drawable/foto_sierra"
    private val datos = listOf(
        PlanDto(10, "Ruta de montaña", "Ronda", foto),
        PlanDto(11, "Centro histórico", "Málaga", null),
        PlanDto(12, "Paseo por la costa", "Nerja", null)
    )
    private val cliente = OkHttpClient.Builder().addInterceptor(Interceptor { cadena ->
        val req = cadena.request()
        val q = req.url.queryParameter("q").orEmpty().trim()
        val fallo = q.equals("error", ignoreCase = true)
        val lista = datos.filter { it.title.contains(q, true) || it.city.contains(q, true) }
        val json = if (fallo) "{\"error\":\"Servicio no disponible\"}" else Gson().toJson(lista)
        Response.Builder().request(req).protocol(Protocol.HTTP_1_1)
            .code(if (fallo) 503 else 200).message(if (fallo) "Service Unavailable" else "OK")
            .body(json.toResponseBody("application/json; charset=utf-8".toMediaType())).build()
    }).build()
    val api: CatalogoApi = Retrofit.Builder().baseUrl("https://catalogo.example/")
        .client(cliente).addConverterFactory(GsonConverterFactory.create())
        .build().create(CatalogoApi::class.java)
}
