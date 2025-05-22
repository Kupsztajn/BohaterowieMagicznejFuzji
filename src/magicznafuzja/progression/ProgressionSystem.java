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
        int xpForNextLevel = level * 100;
        while (xp >= xpForNextLevel) {
            xp -= xpForNextLevel;
            level++;
            levelUp();
            xpForNextLevel = level * 100;
        }
    }

    private void levelUp() {
        System.out.println("Awansowałeś na poziom " + level + "!");
        player.setLevel(level);
        player.setMaxHp(player.getMaxHp() + 2);
        player.setHp(player.getMaxHp());
        player.setMaxMana(player.getMaxMana() + 3);
        player.setMana(player.getMaxMana());
        player.setAttack(player.getAttack() + 1);
        player.setDefense(player.getDefense() + 1);
    }

    public int getLevel() {
        return level;
    }

    public int getXp() {
        return xp;
    }
}
