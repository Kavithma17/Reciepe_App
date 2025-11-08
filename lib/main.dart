import 'package:flutter/material.dart';

// Recipe model
class Recipe {
  final String name;
  final String imageUrl;
  final List<String> ingredients;
  final List<String> steps;

  Recipe({
    required this.name,
    required this.imageUrl,
    required this.ingredients,
    required this.steps,
  });
}

// Sample recipes
final recipes = [
  Recipe(
    name: "Spaghetti Bolognese",
    imageUrl: "https://via.placeholder.com/150",
    ingredients: ["200g spaghetti", "100g minced meat", "Tomato sauce"],
    steps: ["Boil spaghetti", "Cook meat", "Add sauce", "Mix together"],
  ),
  Recipe(
    name: "Pancakes",
    imageUrl: "https://via.placeholder.com/150",
    ingredients: ["100g flour", "2 eggs", "Milk", "Sugar"],
    steps: ["Mix ingredients", "Heat pan", "Pour batter", "Flip pancakes"],
  ),
];

void main() {
  runApp(const MyApp());
}

class MyApp extends StatelessWidget {
  const MyApp({super.key});

  @override
  Widget build(BuildContext context) {
    return MaterialApp(
      title: 'Food Recipe App',
      theme: ThemeData(
        colorScheme: ColorScheme.fromSeed(seedColor: Colors.deepOrange),
      ),
      home: const HomeScreen(),
    );
  }
}

// Home Screen – shows recipe list
class HomeScreen extends StatelessWidget {
  const HomeScreen({super.key});

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(
        title: const Text("Recipes"),
        backgroundColor: Theme.of(context).colorScheme.inversePrimary,
      ),
      body: ListView.builder(
        itemCount: recipes.length,
        itemBuilder: (context, index) {
          final recipe = recipes[index];
          return Card(
            margin: const EdgeInsets.all(8),
            child: ListTile(
              leading: Image.network(
                recipe.imageUrl,
                width: 50,
                height: 50,
                fit: BoxFit.cover,
              ),
              title: Text(recipe.name),
              onTap: () {
                Navigator.push(
                  context,
                  MaterialPageRoute(
                    builder: (_) => RecipeDetailScreen(recipe: recipe),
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

// Recipe Detail Screen
class RecipeDetailScreen extends StatelessWidget {
  final Recipe recipe;
  const RecipeDetailScreen({super.key, required this.recipe});

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(title: Text(recipe.name)),
      body: SingleChildScrollView(
        padding: const EdgeInsets.all(16),
        child: Column(
          crossAxisAlignment: CrossAxisAlignment.start,
          children: [
            Image.network(recipe.imageUrl, height: 200, fit: BoxFit.cover),
            const SizedBox(height: 16),
            const Text("Ingredients",
                style: TextStyle(fontSize: 18, fontWeight: FontWeight.bold)),
            ...recipe.ingredients.map((i) => Text("• $i")),
            const SizedBox(height: 16),
            const Text("Steps",
                style: TextStyle(fontSize: 18, fontWeight: FontWeight.bold)),
            ...recipe.steps.asMap().entries.map((e) => Text("${e.key + 1}. ${e.value}")),
          ],
        ),
      ),
    );
  }
}
