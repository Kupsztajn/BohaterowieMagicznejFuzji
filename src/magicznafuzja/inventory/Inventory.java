package magicznafuzja.inventory;

import java.util.ArrayList;
import java.util.List;

public class Inventory {
    private List<String> ingredients;

    public Inventory() {
        this.ingredients = new ArrayList<>();
    }

    public void addIngredient(String ingredient) {
        ingredients.add(ingredient);
        System.out.println("Dodano składnik: " + ingredient);
    }

    public boolean removeIngredient(String ingredient) {
        boolean removed = ingredients.remove(ingredient);
        if (removed) {
            System.out.println("Usunięto składnik: " + ingredient);
        } else {
            System.out.println("Nie znaleziono składnika: " + ingredient);
        }
        return removed;
    }

    public List<String> getIngredients() {
        return new ArrayList<>(ingredients);
    }

    public void listIngredients() {
        System.out.println("Twoje składniki:");
        if (ingredients.isEmpty()) {
            System.out.println("Brak składników w ekwipunku.");
            return;
        }
        for (int i = 0; i < ingredients.size(); i++) {
            System.out.println(i + ": " + ingredients.get(i));
        }
    }

    public void setIngredients(List<String> ingredients) {
        this.ingredients = ingredients;
    }
}
