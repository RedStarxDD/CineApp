package com.usil.trabajo_final.database

import android.content.ContentValues
import android.content.Context
import com.usil.trabajo_final.model.Cine
import com.usil.trabajo_final.model.Pelicula

class CineDAO (contexto:Context) {
    private val dbHelper= AdminSQLiteOpenHelper(contexto, "DBCinepolis",null,1)

    fun registrarObjeto(objeto:Cine):Boolean{
        val db=dbHelper.writableDatabase
        val values=ContentValues().apply {
            put("id",objeto.id)
            put("nombre",objeto.nombre)
            put("direccion",objeto.direccion)
        }
        val result=db.insert("Cine",null,values)
        db.close()
        return result!=-1L
    }

    fun listarObjetos():MutableList<Cine>{
        val db=dbHelper.readableDatabase
        val cursor=db.rawQuery("SELECT id, nombre, direccion FROM Cine",null)
        val lista= mutableListOf<Cine>()

        if(cursor.moveToFirst()){
            do {
                val cine=Cine(cursor.getInt(0),
                    cursor.getString(1),
                    cursor.getString(2)
                )
                lista.add(cine)
            } while (cursor.moveToNext())
        }

        cursor.close()
        db.close()
        return lista
    }

    fun consultarPorId(id:Int):Boolean{
        val db=dbHelper.readableDatabase
        val cursor=db.rawQuery("SELECT id FROM Cine WHERE id=$id", null)
        return cursor.moveToFirst()
    }
}