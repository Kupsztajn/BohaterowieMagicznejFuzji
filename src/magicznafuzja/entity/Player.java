package magicznafuzja.entity;

import magicznafuzja.combat.Combatant;
import magicznafuzja.combat.StatusEffect;
import magicznafuzja.inventory.Inventory;
import magicznafuzja.magic.SpellBook;
import magicznafuzja.progression.ProgressionSystem;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.ArrayList;
import java.util.List;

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
    private List<StatusEffect> activeStatusEffects;

    private int level = 1;

    @JsonIgnore
    private ProgressionSystem progressionSystem;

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
        this.activeStatusEffects = new ArrayList<>();
        this.progressionSystem = new ProgressionSystem(this);
        this.level = progressionSystem.getLevel();
    }

    public Player() {
        this.progressionSystem = new ProgressionSystem(this);
    }

    // Gettery i settery

    public int getHp() {
        return hp;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }

    public int getMaxHp() {
        return maxHp;
    }

    public int getMana() {
        return mana;
    }

    public void setMana(int mana) {
        this.mana = mana;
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

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public ProgressionSystem getProgressionSystem() {
        return progressionSystem;
    }

    public void setProgressionSystem(ProgressionSystem progressionSystem) {
        this.progressionSystem = progressionSystem;
    }

    // Mnożnik obrażeń zaklęć zależny od poziomu
    public double getSpellDamageMultiplier() {
        return 1.0 + 0.05 * (level - 1);
    }

    public void takeDamage(int damage) {
        int actualDamage = damage < 0 ? 0 : damage;
        this.setHp(this.hp - actualDamage);
        System.out.println("Gracz otrzymuje " + actualDamage + " obrażeń. HP: " + this.hp + "/" + this.maxHp);
    }

    @Override
    public void heal(int amount) {
        int newHP = Math.min(getHp() + Math.max(0, amount), getMaxHp());
        setHp(newHP);
        System.out.println("Gracz leczy się o " + amount + ". HP: " + getHp() + "/" + getMaxHp());
    }

    @Override
    public void processStatusEffects() {
        List<StatusEffect> toRemove = new ArrayList<>();
        for (StatusEffect effect : activeStatusEffects) {
            effect.applyEffect(this);
            effect.decrementDuration();
            if (effect.getDuration() <= 0) {
                toRemove.add(effect);
                System.out.println("Efekt " + effect.getType() + " na " + name + " wygasł.");
            }
        }
        activeStatusEffects.removeAll(toRemove);
    }

    public void removeAllStatusEffects() {
        activeStatusEffects.clear();
    }

    public List<StatusEffect> getActiveStatusEffects() {
        return activeStatusEffects;
    }

    @Override
    public void addStatusEffect(StatusEffect effect) {
        activeStatusEffects.add(effect);
        System.out.println("Jesteś teraz pod wpływem efektu: " + effect.getType());
    }

    @Override
    public boolean isAlive() {
        return getHp() > 0;
    }

    public String getName() {
        return name;
    }

    public boolean useMana(int cost) {
        if (cost <= 0) {
            System.out.println("Zużyto 0 many. Pozostało: " + mana);
            return true;
        }
        if (mana >= cost) {
            mana -= cost;
            System.out.println("Zużyto " + cost + " many. Pozostało: " + mana);
            return true;
        } else {
            System.out.println("Brak many!");
            return false;
        }
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAttack(int attack) {
        this.attack = attack;
    }

    public void setDefense(int defense) {
        this.defense = defense;
    }

    public void setMaxHp(int maxHp) {
        this.maxHp = maxHp;
        if (hp > maxHp) hp = maxHp;
    }

    public void setMaxMana(int maxMana) {
        this.maxMana = maxMana;
        if (mana > maxMana) mana = maxMana;
    }

    public void regenMana(int amount) {
        int newMana = Math.min(getMana() + Math.max(0, amount), getMaxMana());
        setMana(newMana);
        System.out.println("Gracz odnawia manę o " + amount + ". Mana: " + getMana() + "/" + getMaxMana());
    }
}
