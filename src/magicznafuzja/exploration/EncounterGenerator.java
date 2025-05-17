package magicznafuzja.exploration;

import magicznafuzja.entity.Enemy;

import java.util.List;
import java.util.Random;

public class EncounterGenerator {
    private final Random rng;
    private final List<Enemy> enemies;


    public EncounterGenerator(Random rng, List<Enemy> enemies) {
        this.rng = rng;
        this.enemies = enemies;
    }


    public String rollEvent(int roll) {
        if (roll <= 50) return "Enemy";
        else if (roll <= 80) return "Chest";
        else if (roll <= 95) return "Monolith";
        else return "RareEvent";
    }

    public Enemy generateEnemy() {
        if (enemies == null || enemies.isEmpty()) {
            // Jeśli lista jest pusta, zwróć domyślnego Goblina
            return new Enemy("Nieznany Goblin", 30, 5, 2, "ogień", "woda", null);
        }
        int index = rng.nextInt(enemies.size());
        Enemy template = enemies.get(index);

        // Stwórz nową instancję przeciwnika na podstawie wzorca (żeby nie modyfikować oryginału)
        return new Enemy(
                template.getName(),
                template.getMaxHp(),
                template.getAttack(),
                template.getDefense(),
                template.getElementalWeakness(),
                template.getElementalResistance(),
                template.getAttackStatusEffect()
        );
    }

}
