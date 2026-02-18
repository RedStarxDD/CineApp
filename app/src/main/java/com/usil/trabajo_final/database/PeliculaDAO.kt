package com.usil.trabajo_final.database

import android.content.ContentValues
import android.content.Context
import com.usil.trabajo_final.model.Pelicula

class PeliculaDAO (contexto:Context) {
    private val dbHelper= AdminSQLiteOpenHelper(contexto, "DBCinepolis",null,1)

    fun registrarObjeto(objeto:Pelicula):Boolean{
        val db=dbHelper.writableDatabase
        val values=ContentValues().apply {
            put("id",objeto.id)
            put("titulo",objeto.titulo)
            put("genero",objeto.genero)
            put("duracion",objeto.duracion)
        }
        val result=db.insert("Pelicula",null,values)
        db.close()
        return result!=-1L
    }

    fun listarObjetos():MutableList<Pelicula>{
        val db=dbHelper.readableDatabase
        val cursor=db.rawQuery("SELECT id, titulo, genero, duracion FROM Pelicula",null)
        val lista= mutableListOf<Pelicula>()

        if(cursor.moveToFirst()){
            do {
                val pelicula=Pelicula(cursor.getInt(0),
                    cursor.getString(1),
                    cursor.getString(2),
                    cursor.getInt(3)
                )
                lista.add(pelicula)
            } while (cursor.moveToNext())
        }

        cursor.close()
        db.close()
        return lista
    }

    fun consultarPorId(id:Int):Boolean{
        val db=dbHelper.readableDatabase
        val cursor=db.rawQuery("SELECT id FROM Pelicula WHERE id=$id", null)
        return cursor.moveToFirst()
    }
}