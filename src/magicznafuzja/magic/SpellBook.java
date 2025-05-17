package magicznafuzja.magic;

import java.util.HashSet;
import java.util.Set;

public class SpellBook {
    private Set<Spell> knownSpells;

    public SpellBook() {
        this.knownSpells = new HashSet<>();
    }

    public Set<Spell> getKnownSpells() {
        return knownSpells;
    }

    public void setKnownSpells(Set<Spell> knownSpells) {
        this.knownSpells = knownSpells;
    }

    public void discover(Spell spell) {
        knownSpells.add(spell);
        System.out.println("Odkryto nowe zaklęcie: " + spell.getName());
    }

    public boolean knowsSpell(String spellName) {
        return knownSpells.stream()
                .anyMatch(spell -> spell.getName().equalsIgnoreCase(spellName));
    }

    public Spell getSpellByName(String spellName) {
        return knownSpells.stream()
                .filter(spell -> spell.getName().equalsIgnoreCase(spellName))
                .findFirst()
                .orElse(null);
    }

    public void listSpells() {
        System.out.println("Znane zaklęcia:");
        if (knownSpells.isEmpty()) {
            System.out.println("Brak odkrytych zaklęć.");
            return;
        }
        for (Spell spell : knownSpells) {
            System.out.println(
                    "- " + spell.getName() +
                            " - moc: " + (Math.max(spell.getPower(), 0)) +
                            " żywioł: " + spell.getElement()
            );
        }
    }
}
