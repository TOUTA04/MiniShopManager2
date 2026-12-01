package com.example.minishopmanager

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ProfileActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_profile)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val nom = intent.getStringExtra(LoginActivity.EXTRA_USER) ?: "-"
        val panier = DBHelper(this).lirePanier()

        findViewById<TextView>(R.id.tvProfileName).text = getString(R.string.profile_name, nom)
        findViewById<TextView>(R.id.tvProfileCount).text = getString(R.string.profile_count, panier.size)
        findViewById<TextView>(R.id.tvProfileTotal).text =
            getString(R.string.profile_total, panier.sumOf { it.prix })
    }
}
