package magicznafuzja.magic;

import magicznafuzja.combat.StatusEffect;

import java.util.List;

public class Spell {
    private String name;
    private List<String> recipe;
    private String element;
    private int power;
    private int manaCost;
    private StatusEffect spellStatusEffect;

    // Konstruktor bezargumentowy potrzebny do Jacksona
    public Spell() {
    }

    public Spell(String name, List<String> recipe, String element, int power, int manaCost, StatusEffect spellStatusEffect) {
        this.name = name;
        this.recipe = recipe;
        this.element = element;
        this.power = power;
        this.manaCost = manaCost;
        this.spellStatusEffect = spellStatusEffect;
    }

    // Gettery i settery
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public List<String> getRecipe() { return recipe; }
    public void setRecipe(List<String> recipe) { this.recipe = recipe; }

    public String getElement() { return element; }
    public void setElement(String element) { this.element = element; }

    public int getPower() { return power; }
    public void setPower(int power) { this.power = power; }

    public int getManaCost() { return manaCost; }
    public void setManaCost(int manaCost) { this.manaCost = manaCost; }

    public StatusEffect getSpellStatusEffect() { return spellStatusEffect; }
    public void setSpellStatusEffect(StatusEffect spellStatusEffect) { this.spellStatusEffect = spellStatusEffect; }
}
