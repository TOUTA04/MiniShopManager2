package com.example.minishopmanager

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ListView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

/** Affiche les produits enregistrés dans la table SQLite "panier". */
class PanierActivity : AppCompatActivity() {

    private lateinit var dbHelper: DBHelper
    private lateinit var adapter: ProductAdapter
    private lateinit var listView: ListView
    private lateinit var tvVide: TextView
    private lateinit var tvTotal: TextView
    private var panier: List<Product> = emptyList()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_panier)

        dbHelper = DBHelper(this)
        listView = findViewById(R.id.listViewPanier)
        tvVide = findViewById(R.id.tvPanierVide)
        tvTotal = findViewById(R.id.tvTotal)

        adapter = ProductAdapter(this, panier)
        listView.adapter = adapter

        // Personnalisation : appui long = retirer un article
        listView.setOnItemLongClickListener { _, _, position, _ ->
            val produit = panier[position]
            dbHelper.supprimer(produit.id)
            Toast.makeText(this, getString(R.string.supprime_panier, produit.nom), Toast.LENGTH_SHORT).show()
            rafraichir()
            true
        }

        findViewById<Button>(R.id.btnVider).setOnClickListener {
            dbHelper.vider()
            Toast.makeText(this, R.string.panier_vide_toast, Toast.LENGTH_SHORT).show()
            rafraichir()
        }

        rafraichir()
    }

    private fun rafraichir() {
        panier = dbHelper.lirePanier()
        adapter.update(panier)
        val vide = panier.isEmpty()
        tvVide.visibility = if (vide) View.VISIBLE else View.GONE
        listView.visibility = if (vide) View.GONE else View.VISIBLE
        tvTotal.text = getString(R.string.total, panier.sumOf { it.prix })
    }
}
