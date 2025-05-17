package magicznafuzja.combat;

public interface Combatant {
    //TODO: w sumie chyba część metod związanych z status effects mogła by tu być (bo player i enemy implementuja ten interfejs i oni jako jedyni maja wszystkie podobne funkcje) ale to jest kupa roboty i nie widze chyba sensu
    int getHp();
    void setHp(int hp);
    int getAttack();
    int getDefense();
    void takeDamage(int damage);
    void heal(int amount);
    void processStatusEffects();
    void addStatusEffect(StatusEffect effect);
    boolean isAlive();
}
