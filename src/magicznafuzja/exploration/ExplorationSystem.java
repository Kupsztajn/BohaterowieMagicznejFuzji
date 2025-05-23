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
                //System.out.println("Spotykasz wroga! Zaczyna się walka.");
                //startCombat();
                rareEvent();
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

    private void rareEvent() {
        int eventType = rng.nextInt(7); // 0-3 losowo
        switch (eventType) {
            case 0:
                System.out.println("Występuje rzadkie wydarzenie eksploracji. Czujesz magiczną aurę...");
                System.out.println();
                System.out.println("  *   *  ");
                System.out.println("    *    ");
                System.out.println(" \\_____/ ");
                System.out.println();
                System.out.println("Magiczna moc przepływa przez ciebie!");
                break;
            case 1:
                System.out.println("Znajdujesz starożytną księgę sztuk walki.");
                System.out.println("Jej moc sprawia że otrzymujesz +5 do ataku.");
                player.setAttack(player.getAttack() + 5);
                break;
            case 2:
                System.out.println("Nagle czujesz przypływ energii. Twoje zdrowie się odnawia!");
                player.heal(20);

                break;
            case 3:
                System.out.println("Pojawia się tajemniczy czarodziej, który przekazuje ci 15 sztuk many.");
                player.regenMana(15);
                break;
            case 4:
                System.out.println("Znajdujesz LEGENDARNY MIECZ.");
                System.out.println("Otrzymujesz +15 do ataku.");
                player.setAttack(player.getAttack() + 15);
                break;
            case 5:
                System.out.println("Znajdujesz sakwę. Od teraz możesz nieść więcej many.");
                System.out.println("Otrzymujesz +25 do maksymalnej ilości posiadania many.");
                player.setMaxMana(player.getMaxMana() + 25);
                break;
            case 6:
                System.out.println("Spotykasz śliczną boginię Wieczności. Obdarowuję cię ona życiem i miłością <33");
                System.out.println("Twoje maksymalne punkty życia zostały zwiększone o 25 hp");
                System.out.println("Twoje punkty życia zostały zwiększone o 25 hp");
                player.setMaxHp(player.getMaxHp() + 25);
                player.setHp(player.getHp() + 25);
                System.out.println("Bogini Wieczności macha do ciebie na pożegnanie <33");
                break;
        }
    }


    public EncounterGenerator getEncounterGenerator() {
        return encounterGenerator;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }
}
