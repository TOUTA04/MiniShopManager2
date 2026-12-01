import 'package:flutter_test/flutter_test.dart';
import 'package:flutter_tp5_navigation/main.dart';

void main() {
  testWidgets('Navigation aller / retour', (WidgetTester tester) async {
    await tester.pumpWidget(const MyApp());
    expect(find.text('Bienvenue dans Flutter'), findsOneWidget);

    await tester.tap(find.text('Aller à la page suivante'));
    await tester.pumpAndSettle();
    expect(find.text('Vous êtes sur le deuxième écran'), findsOneWidget);

    await tester.tap(find.text('Retour'));
    await tester.pumpAndSettle();
    expect(find.text('Bienvenue dans Flutter'), findsOneWidget);
  });
}
