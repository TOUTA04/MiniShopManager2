import 'package:flutter/material.dart';
import 'product.dart';
import 'added_list.dart';
import 'added_products_page.dart';

class CataloguePage extends StatefulWidget {
  const CataloguePage({super.key});

  @override
  State<CataloguePage> createState() => _CataloguePageState();
}

class _CataloguePageState extends State<CataloguePage> {
  // Données imposées (catalogue fixe) + une icône par produit
  final List<Product> catalogue = const [
    Product("Téléphone", 1200, icon: Icons.smartphone),
    Product("Casque Bluetooth", 150, icon: Icons.headphones),
    Product("Montre connectée", 300, icon: Icons.watch),
    Product("Chargeur USB", 40, icon: Icons.power),
    Product("Clavier Sans Fil", 80, icon: Icons.keyboard),
  ];

  Future<void> _ouvrirPanier() async {
    // Ferme le SnackBar en cours pour qu'il ne cache pas le bouton "Vider la liste"
    ScaffoldMessenger.of(context).hideCurrentSnackBar();
    await Navigator.push(
      context,
      MaterialPageRoute(builder: (_) => const AddedProductsPage()),
    );
    // Au retour, on rafraîchit le compteur du panier
    setState(() {});
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(
        title: const Text("Catalogue MiniShop"),
        actions: [
          // Icône "liste" + badge avec le nombre de produits ajoutés
          IconButton(
            tooltip: "Produits ajoutés",
            icon: Badge(
              isLabelVisible: addedProducts.isNotEmpty,
              label: Text("${addedProducts.length}"),
              backgroundColor: Theme.of(context).colorScheme.secondary,
              child: const Icon(Icons.list),
            ),
            onPressed: _ouvrirPanier,
          ),
        ],
      ),
      body: ListView.builder(
        padding: const EdgeInsets.all(8),
        itemCount: catalogue.length,
        itemBuilder: (context, index) {
          final p = catalogue[index];
          return Card(
            child: ListTile(
              leading: CircleAvatar(
                backgroundColor: const Color(0xFFBBDEFB),
                child: Icon(p.icon, color: const Color(0xFF0D47A1)),
              ),
              title: Text(p.name,
                  style: const TextStyle(fontWeight: FontWeight.bold)),
              subtitle: Text("${p.price.toStringAsFixed(0)} DT"),
              trailing: const Icon(Icons.add_shopping_cart,
                  color: Color(0xFFFF7043)),
              onTap: () {
                setState(() {
                  addedProducts.add(p);
                });
                ScaffoldMessenger.of(context).hideCurrentSnackBar();
                ScaffoldMessenger.of(context).showSnackBar(
                  SnackBar(
                    content: Text("Produit ajouté : ${p.name}"),
                    duration: const Duration(seconds: 1),
                  ),
                );
              },
            ),
          );
        },
      ),
    );
  }
}
