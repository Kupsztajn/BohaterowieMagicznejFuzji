package magicznafuzja.entity;

import magicznafuzja.combat.Combatant;
import java.util.ArrayList;
import java.util.List;
import magicznafuzja.combat.StatusEffect;

public class Enemy implements Combatant {
    private String name;
    private int hp;
    private int maxHp;
    private int attack;
    private int defense;
    private String elementalWeakness;
    private String elementalResistance;
    private List<StatusEffect> activeStatusEffects;
    private StatusEffect attackStatusEffect;
    private int xpReward;

    public Enemy() {
        this.activeStatusEffects = new ArrayList<>();
    }

    public Enemy(String name, int maxHp, int attack, int defense, String elementalWeakness, String elementalResistance, StatusEffect attackStatusEffect, int xpReward) {
        this.name = name;
        this.maxHp = maxHp;
        this.hp = maxHp;
        this.attack = attack;
        this.defense = defense;
        this.elementalWeakness = elementalWeakness;
        this.elementalResistance = elementalResistance;
        this.activeStatusEffects = new ArrayList<>();
        this.attackStatusEffect = attackStatusEffect;
        this.xpReward = xpReward;
    }

    public String getName() {
        return name;
    }

    @Override
    public int getHp() {
        return hp;
    }

    @Override
    public void setHp(int hp) {
        this.hp = Math.min(hp, maxHp);
        if (this.hp < 0) this.hp = 0;
    }

    public int getMaxHp() {
        return maxHp;
    }

    @Override
    public int getAttack() {
        return attack;
    }

    @Override
    public int getDefense() {
        return defense;
    }

    public String getElementalWeakness() {
        return elementalWeakness;
    }

    public String getElementalResistance() {
        return elementalResistance;
    }

    @Override
    public boolean isAlive() {
        return hp > 0;
    }

    @Override
    public void heal(int amount) {
        int newHp = Math.min(hp + amount, maxHp);
        setHp(newHp);
        System.out.println(name + " leczy się o " + amount + ". HP: " + hp + "/" + maxHp);
    }

    @Override
    public void takeDamage(int damage) {
        int actualDamage = damage < 0 ? 0 : damage;
        this.setHp(this.hp - actualDamage);
        System.out.println(name + " otrzymuje " + actualDamage + " obrażeń. HP: " + this.hp + "/" + this.maxHp);
    }

    public void addStatusEffect(StatusEffect effect) {
        activeStatusEffects.add(effect);
        System.out.println(name + " jest teraz pod wpływem efektu: " + effect.getType());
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

    public List<StatusEffect> getActiveStatusEffects() {
        return activeStatusEffects;
    }

    public StatusEffect getAttackStatusEffect() {
        return attackStatusEffect;
    }

    public void setAttackStatusEffect(StatusEffect x) {
        attackStatusEffect = x;
    }

    public int getXpReward() {
        return xpReward;
    }

    public void setXpReward(int xpReward) {
        this.xpReward = xpReward;
    }
}
