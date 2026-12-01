package com.example.minishopmanager

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.edit

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val nom = intent.getStringExtra(LoginActivity.EXTRA_USER) ?: "Eya Benzarti"
        findViewById<TextView>(R.id.tvWelcome).text = getString(R.string.welcome, nom)

        findViewById<Button>(R.id.btnNext).setOnClickListener {
            Toast.makeText(this, "Bonjour $nom !", Toast.LENGTH_SHORT).show()
            startActivity(Intent(this, CatalogueActivity::class.java))
        }

        findViewById<Button>(R.id.btnPanier).setOnClickListener {
            startActivity(Intent(this, PanierActivity::class.java))
        }

        findViewById<Button>(R.id.btnProfile).setOnClickListener {
            val i = Intent(this, ProfileActivity::class.java)
            i.putExtra(LoginActivity.EXTRA_USER, nom)
            startActivity(i)
        }

        findViewById<Button>(R.id.btnLogout).setOnClickListener {
            getSharedPreferences(LoginActivity.PREFS, MODE_PRIVATE).edit { clear() }
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }

        Log.d("LIFECYCLE", "onCreate appelé")
    }

    override fun onStart() {
        super.onStart()
        Log.d("LIFECYCLE", "onStart appelé")
    }

    override fun onResume() {
        super.onResume()
        Log.d("LIFECYCLE", "onResume appelé")
    }

    override fun onPause() {
        super.onPause()
        Log.d("LIFECYCLE", "onPause appelé")
    }

    override fun onStop() {
        super.onStop()
        Log.d("LIFECYCLE", "onStop appelé")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("LIFECYCLE", "onDestroy appelé")
    }
}
