package com.example.minishopmanager

/**
 * Un produit du catalogue (ou une ligne du panier).
 * id = identifiant en base (0 pour un produit du catalogue).
 */
data class Product(
    val nom: String,
    val prix: Int,
    val imageRes: Int,
    val id: Long = 0
) {
    companion object {
        /** Associe un nom de produit à son image dans res/drawable. */
        fun imagePour(nom: String): Int = when (nom) {
            "Téléphone" -> R.drawable.telephone
            "Casque Bluetooth" -> R.drawable.casque
            "Montre connectée" -> R.drawable.montre
            "Chargeur USB" -> R.drawable.chargeur
            else -> R.drawable.accessoires
        }
    }
}
