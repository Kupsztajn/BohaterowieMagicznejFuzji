//TODO: system levelovania??? chociaż sam nie wiem, ogólne podwaliny są, player ma defense, attack itd.
package magicznafuzja.progression;

import magicznafuzja.entity.Player;

public class ProgressionSystem {
    private int xp;
    private int level;
    private Player player;

    public ProgressionSystem(Player player) {
        this.player = player;
        this.xp = 0;
        this.level = 1;
    }

    public void addXp(int amount) {
        xp += amount;
        System.out.println("Zdobyłeś " + amount + " XP.");
        checkLevelUp();
    }

    private void checkLevelUp() {
        int xpForNextLevel = level * 100; // przykładowy próg
        while (xp >= xpForNextLevel) {
            xp -= xpForNextLevel;
            level++;
            levelUp();
            xpForNextLevel = level * 100;
        }
    }

    private void levelUp() {
        System.out.println("Awansowałeś na poziom " + level + "!");
        player.setHp(player.getMaxHp() + 2);
        player.setMana(player.getMaxMana() + 3);
        // Podbij max HP i many i statystyki
        // Możesz też dodać wzrost attack/defense, tutaj uproszczone
    }

    public int getLevel() {
        return level;
    }

    public int getXp() {
        return xp;
    }
}
