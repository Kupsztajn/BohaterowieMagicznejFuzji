package magicznafuzja.magic;

import magicznafuzja.entity.Enemy;
import magicznafuzja.entity.Player;
import magicznafuzja.inventory.Inventory;
import magicznafuzja.io.ConsoleUI;

import java.util.*;

public class CraftingSystem {
    private final List<Spell> spells;
    private final List<Ingredient> ingredients;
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

    public void craftOutsideCombat(List<Integer> invIdx, Player player) {
        List<String> used = indicesToIngredients(invIdx, player.getInventory().getIngredients());
        if (used == null) return;                // błędne indeksy

        Spell spell = recipeMap.get(key(used));  // ← teraz zwykły Spell

        if (spell != null) {
            if (!discover(spell,player)) {
                ConsoleUI.displayMessage("Już znasz to zaklęcie: " + spell.getName());
                return;
            } else {
                ConsoleUI.displayMessage("Stworzyłeś zaklęcie: " + spell.getName());
                for(var x : used) {
                    player.getInventory().removeIngredient(x);
                }
            }
        } else {                                 // PORAŻKA
            ConsoleUI.displayMessage("Zła receptura – składniki przepadają!");
            for(var x : used) {
                player.getInventory().removeIngredient(x);
            }
        }
    }

    public void improviseInCombat(List<Integer> invIdx,
                                  Player player,
                                  Enemy enemy) {
        List<String> bag  = player.getInventory().getIngredients();
        List<String> used = indicesToIngredients(invIdx, bag);
        if (used == null) return;

        Spell spell = recipeMap.get(key(used));

        if (spell != null) {
            if (!player.useMana(spell.getManaCost())) return;

            int dmg = (int) (spell.getPower() * 1.5);
            enemy.takeDamage(dmg);
            System.out.printf("Improwizacja udana! %s za %d dmg%n",
                    spell.getName(), dmg);

            discover(spell, player);

            for(var x : used) {
                player.getInventory().removeIngredient(x);
            }

        } else {                                 // pudło
            ConsoleUI.displayMessage("Improwizacja nieudana – tracisz 5 HP!");
            player.takeDamage(5);
            for(var x : used) {
                player.getInventory().removeIngredient(x);
            }
        }
    }

    private List<String> indicesToIngredients(List<Integer> idx,
                                              List<String> bag) {
        List<String> out = new ArrayList<>();
        for (int i : idx) {
            if (i < 0 || i >= bag.size()) {
                System.out.println("Błędny indeks składnika: " + i);
                return null;
            }
            out.add(bag.get(i));
        }
        return out;
    }

    private boolean discover(Spell s, Player p) {
        if (!p.getSpellBook().knowsSpell(s.getName())) {
            p.getSpellBook().discover(s);
            return true;
        }
        return false;
    }

    private String key(List<String> list) {
        List<String> sorted = new ArrayList<>(list);
        Collections.sort(sorted);
        return String.join("+", sorted).toLowerCase();
    }
}
