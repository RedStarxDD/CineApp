package com.usil.trabajo_final.database

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class AdminSQLiteOpenHelper (
    contexto:Context,
    nombre:String,
    factory:SQLiteDatabase.CursorFactory?,
    version:Int)
    : SQLiteOpenHelper (contexto,nombre,factory,version) {
    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL("CREATE TABLE IF NOT EXISTS Pelicula(id INTEGER PRIMARY KEY, titulo TEXT, genero TEXT, duracion TEXT)")
        db.execSQL("CREATE TABLE IF NOT EXISTS Cine(id INTEGER PRIMARY KEY, nombre TEXT, direccion TEXT)")
        db.execSQL("CREATE TABLE IF NOT EXISTS Funcion(id INTEGER PRIMARY KEY, sala INTEGER, fecha TEXT, pelicula TEXT, cine TEXT)")
        db.execSQL("CREATE TABLE IF NOT EXISTS Butaca(id INTEGER PRIMARY KEY, fila TEXT, numero TEXT, sala INTEGER, fecha TEXT, pelicula TEXT, cine TEXT)")
    }

    override fun onUpgrade(db: SQLiteDatabase?, oldVersion: Int, newVersion: Int) {
        TODO("Not yet implemented")
    }
}