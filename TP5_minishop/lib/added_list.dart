import 'product.dart';

/// Liste globale (mémoire interne) des produits ajoutés au panier.
List<Product> addedProducts = [];

/// Personnalisation : total du panier.
double get totalPanier => addedProducts.fold(0, (sum, p) => sum + p.price);
