package com.usil.trabajo_final.model

import com.google.gson.annotations.SerializedName

data class Cine(
    @SerializedName("id_Cine")
    val id:Int,
    val nombre:String,
    val direccion:String,
    val funciones:Any?=null
)
