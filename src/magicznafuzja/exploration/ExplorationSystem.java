package magicznafuzja.exploration;

import magicznafuzja.combat.CombatSystem;
import magicznafuzja.entity.Enemy;
import magicznafuzja.entity.Player;
import magicznafuzja.magic.CraftingSystem;

import java.util.List;
import java.util.Random;

public class ExplorationSystem {
    private final Random rng;
    private Player player;
    private final CraftingSystem craftingSystem;
    private final EncounterGenerator encounterGenerator;

    public ExplorationSystem(Player player, CraftingSystem craftingSystem, List<Enemy> enemies) {
        this.rng = new Random();
        this.player = player;
        this.craftingSystem = craftingSystem;
        this.encounterGenerator = new EncounterGenerator(rng, enemies);
    }

    public void exploreTurn() {
        int roll = rng.nextInt(100) + 1;
        String event = encounterGenerator.rollEvent(roll);
        switch (event) {
            case "Enemy":
                System.out.println("Spotykasz wroga! Zaczyna się walka.");
                startCombat();
                return;
            case "Chest":
                openChest();
                return;
            case "Monolith":
                discoverMonolith();
                return;
            case "RareEvent":
                rareEvent();
                return;
            default:

                System.out.println("Nieznane wydarzenie eksploracji.");
                return;
        }
    }

    private void startCombat() {
        Enemy enemy = encounterGenerator.generateEnemy();
        CombatSystem combatSystem = new CombatSystem(player, enemy, craftingSystem);
        combatSystem.startCombat();
    }

    private void openChest() {
        int count = rng.nextInt(5) + 2;
        System.out.println("Otwierasz skrzynię i znajdujesz składniki:");
        for (int i = 0; i < count; i++) {
            String ingredient = craftingSystem.getRandomIngredient(rng);
            player.getInventory().addIngredient(ingredient);
        }
    }

    private void discoverMonolith() {
        System.out.println("Znajdujesz monolit, który odsłania recepture zaklęcia.");

        var spells = craftingSystem.getSpells();
        if (spells.isEmpty()) {
            System.out.println("Niestety, nie masz żadnych zaklęć w systemie.");
            return;
        }

        // Losuj zaklęcie
        int index = rng.nextInt(spells.size());
        var spell = spells.get(index);

        // Pokaż nazwę zaklęcia i jego składniki (recepturę)
        System.out.println("Zaklęcie: " + spell.getName());
        System.out.println("Składniki tego zaklęcia to:");
        for (String ingredient : spell.getRecipe()) {
            System.out.println("- " + ingredient);
        }
    }

    //TODO: nie no to jest do zmiany xDD
    private void rareEvent() {
        System.out.println("Występuje rzadkie wydarzenie eksploracji. Czujesz magiczną aurę...");
        System.out.println();
        System.out.println("  *   *  ");
        System.out.println("    *    ");
        System.out.println(" \\_____/ ");
        System.out.println();
        System.out.println("Magiczna moc przepływa przez ciebie!");
    }


    public EncounterGenerator getEncounterGenerator() {
        return encounterGenerator;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }
}
