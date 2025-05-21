package magicznafuzja.io;

import magicznafuzja.combat.StatusEffect;
import magicznafuzja.entity.Player;

import java.util.List;

public final class ConsoleUI {

    public static ConsoleArt Art;

    public static void initConsoleArt(){
        Art = new ConsoleArt();
    }

    public static void displayWelcomeMessage() {
        initConsoleArt();
        Art.DrawTitle();
        ConsoleUI.displayMessage("Witaj w Bohaterach Magicznej Fuzji!");

    }

    public static void displayStatus(Player player) {
        StringBuilder sb = new StringBuilder();
        sb.append("=== Epickie statystyki ===\n");
        sb.append("Bohater: ").append(player.getName()).append("\n");
        sb.append("HP: ").append(player.getHp()).append(" / ").append(player.getMaxHp()).append("\n");
        sb.append("Mana: ").append(player.getMana()).append(" / ").append(player.getMaxMana()).append("\n");
        sb.append("Atak: ").append(player.getAttack()).append("\n");
        sb.append("Obrona: ").append(player.getDefense()).append("\n");

        int invCount = player.getInventory().getIngredients().size();
        sb.append("Składniki w ekwipunku: ").append(invCount).append("\n");

        int spellsCount = player.getSpellBook().getKnownSpells().size();
        sb.append("Znane zaklęcia: ").append(spellsCount).append("\n");

        List<StatusEffect> effects = player.getActiveStatusEffects();
        if (effects.isEmpty()) {
            sb.append("Aktywne efekty: brak\n");
        } else {
            sb.append("Aktywne efekty:\n");
            for (StatusEffect effect : effects) {
                sb.append(" - ").append(effect.getType()).append(" (pozostało ").append(effect.getDuration()).append(" tur)\n");
            }
        }

        ConsoleUI.displayMessage(sb.toString());
    }

    //TODO: naprawić to żeby było coś sensownego
    public static void displayGameOver(int currentExplorationTurn, Player player) {
        Art.DrawGameOver();
    }

    //TODO: metody do kolorowego wyświetlania przebiegu walki, przedmiotów itp. ???

    public static void displayMessage(String s) {
        System.out.println(s);
    }

    public static void displayRunSummary(Player player, int currentExplorationTurn) {
        //TODO: sensowne summary gry
        ConsoleUI.displayMessage("Current exploration turn: " + currentExplorationTurn);
        ConsoleUI.displayMessage("Current player: " + player.getName());
    }

    public static void displayTurns(int currentExplorationTurn, int MAX_EXPLORATION_TURNS) {
        ConsoleUI.displayMessage("Aktualna tura: " + currentExplorationTurn);
        ConsoleUI.displayMessage("Max tur: " + MAX_EXPLORATION_TURNS);
    }

    public static void displayMenu() {
        ConsoleUI.displayMessage(
                "Oto Twoja lista dostępnych komend, zawsze jezeli bedziesz chcial na nie spojrzec wpisz >help:\n" +
                        "quit    - zakończ grę\n" +
                        "load    - wczytaj zapisany stan gry\n" +
                        "save    - zapisz aktualny stan gry\n" +
                        "stats   - pokaż statystyki bohatera\n" +
                        "spells  - wyświetl dostępne zaklęcia\n" +
                        "rest    - odpocznij i odzyskaj zdrowie\n" +
                        "craft   - stworz zaklecie\n" +
                        "inv     - pokaż ekwipunek\n" +
                        "explore - eksploruj świat gry\n"
        );
    }
}
