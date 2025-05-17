package magicznafuzja.entity;

import magicznafuzja.combat.Combatant;
import magicznafuzja.inventory.Inventory;
import magicznafuzja.magic.SpellBook;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
@JsonIgnoreProperties(ignoreUnknown = true)
public class Player implements Combatant {
    private int hp;
    private String name;
    private int maxHp;
    private int mana;
    private int maxMana;
    private int attack;
    private int defense;
    private Inventory inventory;
    private SpellBook spellBook;

    public Player(String name, int maxHp, int maxMana, int attack, int defense) {
        this.name = name;
        this.maxHp = maxHp;
        this.hp = maxHp;
        this.maxMana = maxMana;
        this.mana = maxMana;
        this.attack = attack;
        this.defense = defense;
        this.inventory = new Inventory();
        this.spellBook = new SpellBook();
    }

    public Player() {
    }

    // Gettery i settery

    public int getHp() {
        return hp;
    }

    public void setHp(int hp) {
        this.hp = Math.min(hp, maxHp);
        if (this.hp < 0) this.hp = 0;
    }

    public int getMaxHp() {
        return maxHp;
    }

    public int getMana() {
        return mana;
    }

    public void setMana(int mana) {
        this.mana = Math.min(mana, maxMana);
        if (this.mana < 0) this.mana = 0;
    }

    public int getMaxMana() {
        return maxMana;
    }

    public int getAttack() {
        return attack;
    }

    public int getDefense() {
        return defense;
    }

    public Inventory getInventory() {
        return inventory;
    }

    public SpellBook getSpellBook() {
        return spellBook;
    }

    // Metoda do zadawania obrażeń
    public void takeDamage(int damage) {
        int actualDamage = damage;
        if (damage < 0) actualDamage = 0;
        this.setHp(this.hp - actualDamage);
        System.out.println("Gracz otrzymuje " + actualDamage + " obrażeń. HP: " + this.hp + "/" + this.maxHp);
    }


    @Override
    public void heal(int amount) {
        setHp(getHp() + amount);
        System.out.println("Gracz leczy się o " + amount + ". HP: " + getHp() + "/" + getMaxHp());
    }

    @Override
    public void updateStatusEffects() {
        // Tu możesz dodać logikę aktualizacji statusów gracza
    }

    @Override
    public boolean isAlive() {
        return getHp() > 0;
    }

    public String getName() {
        return name;  // Dodaj pole 'name' w Player i ustaw w konstruktorze
    }

    // Metoda zmniejszania many
    public boolean useMana(int cost) {
        if (mana >= cost) {
            mana -= cost;
            System.out.println("Zużyto " + cost + " many. Pozostało: " + mana);
            return true;
        } else {
            System.out.println("Brak many!");
            return false;
        }
    }
}
