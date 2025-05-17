package magicznafuzja.magic;

import java.util.*;

public class CraftingSystem {
    private final List<Spell> spells;
    private final List<Ingredient> ingredients; // teraz to lista Ingredient, nie String
    private final Map<String, Spell> recipeMap;

    public CraftingSystem(List<Spell> spells, List<Ingredient> ingredients) {
        this.spells = spells != null ? spells : new ArrayList<>();
        this.ingredients = ingredients != null ? ingredients : new ArrayList<>();
        this.recipeMap = new HashMap<>();

        for (Spell spell : this.spells) {
            List<String> sortedRecipe = new ArrayList<>(spell.getRecipe()); // recipe to list of String
            Collections.sort(sortedRecipe);
            String key = String.join("+", sortedRecipe).toLowerCase();
            recipeMap.put(key, spell);
        }
    }

    public Optional<Spell> craft(List<String> usedIngredients) {
        List<String> sorted = new ArrayList<>(usedIngredients);
        Collections.sort(sorted);
        String key = String.join("+", sorted).toLowerCase();

        if (recipeMap.containsKey(key)) {
            return Optional.of(recipeMap.get(key));
        }
        return Optional.empty();
    }

    public String getRandomIngredient(Random rng) {
        if (ingredients.isEmpty()) return null;
        return ingredients.get(rng.nextInt(ingredients.size())).getName(); // Pobieramy nazwę
    }

    public List<Ingredient> getIngredients() {
        return Collections.unmodifiableList(ingredients);
    }

    public List<Spell> getSpells() {
        return Collections.unmodifiableList(spells);
    }
}
