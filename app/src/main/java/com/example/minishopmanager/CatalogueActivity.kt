package com.example.minishopmanager

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import org.json.JSONObject

class CatalogueActivity : AppCompatActivity() {

    private lateinit var dbHelper: DBHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_catalogue)

        dbHelper = DBHelper(this)
        val products = lireProduitsDepuisJSON()

        val listView = findViewById<ListView>(R.id.listViewProduits)
        listView.adapter = ProductAdapter(this, products)

        listView.setOnItemClickListener { _, _, position, _ ->
            val produit = products[position]
            dbHelper.ajouter(produit)
            Toast.makeText(this, getString(R.string.ajoute_panier, produit.nom), Toast.LENGTH_SHORT).show()
        }

        findViewById<Button>(R.id.btnVoirPanier).setOnClickListener {
            startActivity(Intent(this, PanierActivity::class.java))
        }
    }

    /** Lit le fichier assets/produits.json */
    private fun lireProduitsDepuisJSON(): List<Product> {
        val json = assets.open("produits.json").bufferedReader().use { it.readText() }
        val array = JSONObject(json).getJSONArray("produits")
        val liste = ArrayList<Product>()
        for (i in 0 until array.length()) {
            val p = array.getJSONObject(i)
            val nom = p.getString("nom")
            liste.add(Product(nom, p.getInt("prix"), Product.imagePour(nom)))
        }
        return liste
    }
}
