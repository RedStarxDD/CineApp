package com.usil.trabajo_final.database

import android.content.ContentValues
import android.content.Context
import com.usil.trabajo_final.model.Funcion
import java.text.SimpleDateFormat
import java.util.Locale

class FuncionDAO (contexto:Context) {
    private val dbHelper= AdminSQLiteOpenHelper(contexto, "DBCinepolis",null,1)

    fun registrarObjeto(objeto:Funcion):Boolean{
        val db=dbHelper.writableDatabase
        val values=ContentValues().apply {
            put("id",objeto.id)
            put("sala",objeto.sala)
            put("fecha",SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault()).format(objeto.fecha))
            put("pelicula",objeto.pelicula)
            put("cine",objeto.cine)
        }
        val result=db.insert("Funcion",null,values)
        db.close()
        return result!=-1L
    }

    fun listarObjetos():MutableList<Funcion>{
        val db=dbHelper.readableDatabase
        val cursor=db.rawQuery("SELECT id, sala, fecha, pelicula, cine FROM Funcion",null)
        val lista= mutableListOf<Funcion>()

        if(cursor.moveToFirst()){
            do {
                val funcion=Funcion(cursor.getInt(0),
                    cursor.getInt(1),
                    SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault()).parse(cursor.getString(2))!!,
                    cursor.getString(3),
                    cursor.getString(4)
                )
                lista.add(funcion)
            } while (cursor.moveToNext())
        }

        cursor.close()
        db.close()
        return lista
    }

    fun consultarPorId(id:Int):Boolean{
        val db=dbHelper.readableDatabase
        val cursor=db.rawQuery("SELECT id FROM Funcion WHERE id=$id", null)
        return cursor.moveToFirst()
    }
}