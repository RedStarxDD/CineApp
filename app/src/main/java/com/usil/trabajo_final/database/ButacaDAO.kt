package com.usil.trabajo_final.database

import android.content.ContentValues
import android.content.Context
import com.usil.trabajo_final.model.Butaca
import com.usil.trabajo_final.model.Funcion
import java.text.SimpleDateFormat
import java.util.Locale

class ButacaDAO (contexto:Context) {
    private val dbHelper= AdminSQLiteOpenHelper(contexto, "DBCinepolis",null,1)

    fun registrarObjeto(objeto:Butaca):Boolean{
        val db=dbHelper.writableDatabase
        val values=ContentValues().apply {
            put("id",objeto.id)
            put("fila",objeto.fila)
            put("numero",objeto.numero)
            put("sala",objeto.sala)
            put("fecha",SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault()).format(objeto.fecha))
            put("pelicula",objeto.pelicula)
            put("cine",objeto.cine)
        }
        val result=db.insert("Butaca",null,values)
        db.close()
        return result!=-1L
    }

    fun listarObjetos():MutableList<Butaca>{
        val db=dbHelper.readableDatabase
        val cursor=db.rawQuery("SELECT id, fila, numero, sala, fecha, pelicula, cine FROM Butaca",null)
        val lista= mutableListOf<Butaca>()

        if(cursor.moveToFirst()){
            do {
                val butaca=Butaca(cursor.getInt(0),
                    cursor.getString(1),
                    cursor.getInt(2),
                    cursor.getInt(3),
                    SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault()).parse(cursor.getString(4))!!,
                    cursor.getString(5),
                    cursor.getString(6)
                )
                lista.add(butaca)
            } while (cursor.moveToNext())
        }

        cursor.close()
        db.close()
        return lista
    }

    fun consultarPorId(id:Int):Boolean{
        val db=dbHelper.readableDatabase
        val cursor=db.rawQuery("SELECT id FROM Butaca WHERE id=$id", null)
        return cursor.moveToFirst()
    }
}