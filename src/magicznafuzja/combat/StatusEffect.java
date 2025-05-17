package magicznafuzja.combat;


public class StatusEffect {
    private StatusEffectType type;
    private int duration;

    public StatusEffect(StatusEffectType type, int duration) {
        this.type = type;
        this.duration = duration;
    }

    public StatusEffectType getType() {
        return type;
    }

    public int getDuration() {
        return duration;
    }

    public void decrementDuration() {
        duration--;
    }

    public void applyEffect(Combatant target) {
        switch(type) {
            case BURN:
                System.out.println("Efekt Płonący zadaje 5 obrażeń.");
                target.takeDamage(5);
                break;
            case POISON:
                System.out.println("Efekt Zatrucie zadaje 3 obrażenia.");
                target.takeDamage(3);
                break;
            case FREEZE:
                System.out.println("Efekt Zamrożenie - przeciwnik traci turę.");
                // Tutaj w CombatSystem będzie logika pomijania tury
                break;
            case WEAKEN:
                System.out.println("Efekt Osłabienie - atak przeciwnika jest mniejszy.");
                // Można obsłużyć modyfikując statystyki
                break;
            case BLIND:
                System.out.println("Efekt Oślepienie - 50% szansy na pudło.");
                // Logika do walki
                break;
        }
    }
}
