package magicznafuzja.combat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import magicznafuzja.io.ConsoleUI;

@JsonIgnoreProperties(ignoreUnknown = true)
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

    @JsonIgnore
    public boolean isExpired() {
        return duration <= 0;
    }

    public void applyEffect(Combatant target) {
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
                ConsoleUI.displayMessage(target.getName() + " jest zamrożony.");
                break;
            case WEAKNESS:
                ConsoleUI.displayMessage(target.getName() + " jest osłabiony.");
                break;
            case BLINDNESS:
                ConsoleUI.displayMessage(target.getName() + " jest oślepiony.");
                break;
        }

        // Then decrement duration
        decrementDuration();
    }
}