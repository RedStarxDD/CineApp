package com.usil.trabajo_final.model

import com.google.gson.annotations.SerializedName

data class Pelicula(
    @SerializedName("id_Pelicula")
    val id:Int,
    val titulo:String,
    val genero:String,
    val duracion:Int,
    val funciones: Any? = null
)
