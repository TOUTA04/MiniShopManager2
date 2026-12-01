import 'package:flutter/material.dart';
import 'package:flutter_test/flutter_test.dart';
import 'package:flutter_minishop/main.dart';
import 'package:flutter_minishop/added_list.dart';

void main() {
  testWidgets('Ajouter au panier puis vider la liste', (WidgetTester tester) async {
    addedProducts.clear();
    await tester.pumpWidget(const MiniShopApp());
    expect(find.text('Catalogue MiniShop'), findsOneWidget);

    await tester.tap(find.text('Téléphone'));
    await tester.pump();
    expect(find.text('Produit ajouté : Téléphone'), findsOneWidget);
    expect(addedProducts.length, 1);

    await tester.tap(find.byIcon(Icons.list));
    await tester.pumpAndSettle();
    expect(find.text('Produits ajoutés'), findsOneWidget);
    expect(find.text('Total : 1200 DT'), findsOneWidget);

    await tester.tap(find.text('Vider la liste'));
    await tester.pump();
    expect(find.text('Aucun produit ajouté pour le moment.'), findsOneWidget);
  });
}
