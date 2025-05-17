package magicznafuzja.combat;


import magicznafuzja.io.ConsoleUI;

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
                ConsoleUI.displayMessage("Efekt Płonący zadaje 5 obrażeń.");
                target.takeDamage(5);
                break;
            case POISON:
                ConsoleUI.displayMessage("Efekt Zatrucie zadaje 3 obrażenia.");
                target.takeDamage(3);
                break;
            case FREEZE:
                ConsoleUI.displayMessage("Efekt Zamrożenie - przeciwnik traci turę.");
                // Tutaj w CombatSystem będzie logika pomijania tury
                break;
            case WEAKEN:
                ConsoleUI.displayMessage("Efekt Osłabienie - atak przeciwnika jest mniejszy.");
                // Można obsłużyć modyfikując statystyki
                break;
            case BLIND:
                ConsoleUI.displayMessage("Efekt Oślepienie - 50% szansy na pudło.");
                // Logika do walki
                break;
        }
    }
}
