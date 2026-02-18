package com.usil.trabajo_final.model

import com.google.gson.annotations.SerializedName
import java.util.Date

data class Funcion(
    @SerializedName("id_Funcion")
    val id:Int,
    val sala:Int,
    val fecha:Date,
    @SerializedName("nombre_Pelicula")
    val pelicula:String,
    @SerializedName("nombre_Cine")
    val cine:String,
    val butacas:Any?=null
)
