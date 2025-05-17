package magicznafuzja.combat;

public interface Combatant {
    int getHp();
    void setHp(int hp);
    int getAttack();
    int getDefense();
    void takeDamage(int damage);
    void heal(int amount);
    void updateStatusEffects();
    boolean isAlive();
}
