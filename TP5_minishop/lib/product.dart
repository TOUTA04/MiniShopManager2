import 'package:flutter/material.dart';

/// Un produit du catalogue.
class Product {
  final String name;
  final double price;

  /// Personnalisation : chaque produit a sa propre icône.
  final IconData icon;

  const Product(this.name, this.price, {this.icon = Icons.shopping_bag});
}
