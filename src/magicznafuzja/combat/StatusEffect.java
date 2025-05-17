package magicznafuzja.combat;


import magicznafuzja.io.ConsoleUI;


public class StatusEffect {
    private StatusEffectType type;
    private int duration;

    public StatusEffect() {}

    public StatusEffect(StatusEffectType type, int duration) {
        this.type = type;
        this.duration = duration;
    }

    public StatusEffectType getType() {
        return type;
    }

    public void setType(StatusEffectType type) {
        this.type = type;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    // Reszta metody pozostaje bez zmian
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
                ConsoleUI.displayMessage("TODO: Efekt Zamrożenie - pomijanie tury.");
                //TODO: to można dać np. na początku tury gracza/przeciwnika
                // Tutaj w CombatSystem będzie logika pomijania tury
                break;
            case WEAKNESS:
                ConsoleUI.displayMessage("TODO: Efekt Osłabienie - osłabienie ataku.");
                //TODO: o WEAKNESS trzeba się pytać kiedy gracz/przeciwnik zadaje obrażenia
                // Można obsłużyć modyfikując statystyki
                break;
            case BLINDNESS:
                ConsoleUI.displayMessage("TODO: Efekt Oślepienie - 50% szansy na pudło.");
                //TODO: tak samo jak WEAKNESS
                // Logika do walki
                break;
        }
    }
}
