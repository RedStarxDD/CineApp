package com.usil.trabajo_final.database

import com.usil.trabajo_final.model.Butaca
import com.usil.trabajo_final.model.Cine
import com.usil.trabajo_final.model.Cliente
import com.usil.trabajo_final.model.Funcion
import com.usil.trabajo_final.model.Pelicula
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

interface ApiService {
    @GET("peliculaapi")
    suspend fun listarPeliculas():List<Pelicula>

    @GET("cineapi")
    suspend fun listarCines():List<Cine>

    @GET("funcionapi")
    suspend fun listarFunciones():List<Funcion>

    @GET("butacaapi")
    suspend fun listarButacas():List<Butaca>

    @GET("clienteapi/{correo}/{contra}")
    suspend fun devolverCliente(
        @Path("correo") correo: String,
        @Path("contra") contra: String
    ): Response<Cliente>
}