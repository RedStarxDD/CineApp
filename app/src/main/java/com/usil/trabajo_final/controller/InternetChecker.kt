package com.usil.trabajo_final.controller

import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities

object InternetChecker {
    fun tieneConexionInternet(context: Context): Boolean {
        val connectivityManager =
            context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager

        val network = connectivityManager.activeNetwork ?: return false
        val capacidades = connectivityManager.getNetworkCapabilities(network) ?: return false

        return capacidades.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
    }
}