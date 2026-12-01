package com.example.minishopmanager

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DBHelper(context: Context) : SQLiteOpenHelper(context, "minishop.db", null, 1) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(
            """
            CREATE TABLE panier(
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                nom TEXT,
                prix INTEGER
            )
            """
        )
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS panier")
        onCreate(db)
    }

    fun ajouter(product: Product) {
        val values = ContentValues().apply {
            put("nom", product.nom)
            put("prix", product.prix)
        }
        writableDatabase.use { it.insert("panier", null, values) }
    }

    fun lirePanier(): List<Product> {
        val liste = ArrayList<Product>()
        readableDatabase.use { db ->
            db.rawQuery("SELECT id, nom, prix FROM panier ORDER BY id", null).use { c ->
                while (c.moveToNext()) {
                    val nom = c.getString(1)
                    liste.add(Product(nom, c.getInt(2), Product.imagePour(nom), c.getLong(0)))
                }
            }
        }
        return liste
    }

    fun supprimer(id: Long) {
        writableDatabase.use { it.delete("panier", "id = ?", arrayOf(id.toString())) }
    }

    fun vider() {
        writableDatabase.use { it.delete("panier", null, null) }
    }
}
