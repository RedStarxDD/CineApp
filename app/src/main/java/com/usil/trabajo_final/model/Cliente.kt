package com.usil.trabajo_final.model

import com.google.gson.annotations.SerializedName

data class Cliente(
    @SerializedName("id_Cliente")
    val id:Int,
    val nombre:String,
    val correo:String,
)
