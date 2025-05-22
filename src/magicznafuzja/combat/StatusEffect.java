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

    public void decrementDuration() {
        duration--;
    }

    public boolean isExpired() {
        return duration <= 0;
    }

    public void applyEffect(Combatant target) {
        // Apply the effect first
        switch(type) {
            case BURN:
                ConsoleUI.displayMessage(target.getName() + " płonie i otrzymuje 5 obrażeń od ognia.");
                target.takeDamage(5);
                break;
            case POISON:
                ConsoleUI.displayMessage(target.getName() + " jest zatruty i otrzymuje 3 obrażenia od trucizny.");
                target.takeDamage(3);
                break;
            case FREEZE:
                // Efekt zamrożenia jest obsługiwany w CombatSystem - tutaj tylko komunikat
                ConsoleUI.displayMessage(target.getName() + " jest zamrożony.");
                break;
            case WEAKNESS:
                // Efekt osłabienia jest obsługiwany podczas zadawania obrażeń - tutaj tylko komunikat
                ConsoleUI.displayMessage(target.getName() + " jest osłabiony.");
                break;
            case BLINDNESS:
                // Efekt oślepienia jest obsługiwany podczas ataku - tutaj tylko komunikat
                ConsoleUI.displayMessage(target.getName() + " jest oślepiony.");
                break;
        }

        // Then decrement duration
        decrementDuration();
    }
}