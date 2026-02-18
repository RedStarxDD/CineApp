package com.usil.trabajo_final.model

import com.google.gson.annotations.SerializedName
import java.util.Date

data class Butaca(
    @SerializedName("id_Butaca")
    val id:Int,
    val fila:String,
    val numero:Int,
    @SerializedName("sala_Funcion")
    val sala:Int,
    @SerializedName("fecha_Funcion")
    val fecha:Date,
    @SerializedName("nombre_Pelicula")
    val pelicula:String,
    @SerializedName("nombre_Cine")
    val cine:String,
)