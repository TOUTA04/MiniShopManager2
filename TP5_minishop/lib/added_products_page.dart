import 'package:flutter/material.dart';
import 'added_list.dart';

class AddedProductsPage extends StatefulWidget {
  const AddedProductsPage({super.key});

  @override
  State<AddedProductsPage> createState() => _AddedProductsPageState();
}

class _AddedProductsPageState extends State<AddedProductsPage> {
  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(title: const Text("Produits ajoutés")),
      body: Column(
        children: [
          Expanded(
            child: addedProducts.isEmpty
                ? const Center(
                    child: Text("Aucun produit ajouté pour le moment.",
                        style: TextStyle(fontSize: 16)))
                : ListView.builder(
                    itemCount: addedProducts.length,
                    itemBuilder: (context, index) {
                      final p = addedProducts[index];
                      // Personnalisation : glisser pour retirer un produit
                      return Dismissible(
                        // UniqueKey : un même produit peut être ajouté plusieurs fois
                        key: UniqueKey(),
                        direction: DismissDirection.endToStart,
                        background: Container(
                          color: Colors.red,
                          alignment: Alignment.centerRight,
                          padding: const EdgeInsets.only(right: 20),
                          child: const Icon(Icons.delete, color: Colors.white),
                        ),
                        onDismissed: (_) {
                          setState(() {
                            addedProducts.removeAt(index);
                          });
                          ScaffoldMessenger.of(context).showSnackBar(
                            SnackBar(content: Text("${p.name} retiré")),
                          );
                        },
                        child: ListTile(
                          leading: const Icon(Icons.check_circle,
                              color: Colors.green),
                          title: Text(p.name),
                          subtitle: Text("${p.price.toStringAsFixed(0)} DT"),
                          trailing: Icon(p.icon),
                        ),
                      );
                    },
                  ),
          ),
          // Personnalisation : total du panier
          Padding(
            padding: const EdgeInsets.all(12),
            child: Text(
              "Total : ${totalPanier.toStringAsFixed(0)} DT",
              style: const TextStyle(
                  fontSize: 20,
                  fontWeight: FontWeight.bold,
                  color: Color(0xFF0D47A1)),
            ),
          ),
          ElevatedButton.icon(
            icon: const Icon(Icons.delete_sweep),
            label: const Text("Vider la liste"),
            style: ElevatedButton.styleFrom(
              backgroundColor: const Color(0xFFFF7043),
              foregroundColor: Colors.white,
            ),
            onPressed: () {
              setState(() {
                addedProducts.clear();
              });
              ScaffoldMessenger.of(context).showSnackBar(
                const SnackBar(content: Text("Liste vidée")),
              );
            },
          ),
          const SizedBox(height: 16),
        ],
      ),
    );
  }
}
