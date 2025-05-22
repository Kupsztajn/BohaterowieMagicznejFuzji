package magicznafuzja.combat;

import java.util.List;

public interface Combatant {
    String getName();
    int getHp();
    void setHp(int hp);
    int getAttack();
    int getDefense();
    boolean isAlive();
    void heal(int amount);
    void takeDamage(int damage);
    void addStatusEffect(StatusEffect effect);
    void processStatusEffects();
    List<StatusEffect> getActiveStatusEffects();
}