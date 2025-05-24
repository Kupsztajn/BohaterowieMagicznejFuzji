package magicznafuzja.io;

import magicznafuzja.combat.StatusEffect;
import magicznafuzja.entity.Player;

import java.util.List;
import java.util.Scanner;

public final class ConsoleUI {

    public static ConsoleArt Art;

    public static final String ANSI_RESET = "\u001B[0m";
    public static final String ANSI_RED = "\u001B[31m";
    public static final String ANSI_GREEN = "\u001B[32m";
    public static final String ANSI_YELLOW = "\u001B[33m";
    public static final String ANSI_BLUE = "\u001B[34m";
    public static final String ANSI_PURPLE = "\u001B[35m";
    public static final String ANSI_CYAN = "\u001B[36m";
    public static final String ANSI_ORANGE = "\u001B[38;5;208m";

    public static void initConsoleArt() {
        Art = new ConsoleArt();
    }

    public static void displayWelcomeMessage() {
        initConsoleArt();
        Art.DrawTitle();
        displayMessage("Witaj w Bohaterach Magicznej Fuzji!");
    }

    // Wyświetla kolorowy status gracza (użyj przed każdą turą)
    public static void displayStatusColored(Player player) {
        StringBuilder sb = new StringBuilder();

        sb.append(ANSI_YELLOW).append("=== Epickie statystyki ===").append(ANSI_RESET).append("\n");

        sb.append(ANSI_YELLOW).append("Bohater: ").append(player.getName()).append(ANSI_RESET).append("\n");

        sb.append(ANSI_YELLOW).append("Poziom: ").append(player.getLevel()).append(ANSI_RESET).append("\n");

        sb.append(ANSI_RED).append("HP: ").append(player.getHp()).append(" / ").append(player.getMaxHp()).append(ANSI_RESET).append("\n");

        sb.append(ANSI_BLUE).append("Mana: ").append(player.getMana()).append(" / ").append(player.getMaxMana()).append(ANSI_RESET).append("\n");

        sb.append(ANSI_GREEN).append("Atak: ").append(player.getAttack()).append(ANSI_RESET).append("\n");

        sb.append("Obrona: ").append(player.getDefense()).append("\n");

        int invCount = player.getInventory().getIngredients().size();
        sb.append(ANSI_PURPLE).append("Składniki w ekwipunku: ").append(invCount).append(ANSI_RESET).append("\n");

        int spellsCount = player.getSpellBook().getKnownSpells().size();
        sb.append(ANSI_CYAN).append("Znane zaklęcia: ").append(spellsCount).append(ANSI_RESET).append("\n");

        List<StatusEffect> effects = player.getActiveStatusEffects();
        if (effects.isEmpty()) {
            sb.append("Aktywne efekty: brak\n");
        } else {
            sb.append(ANSI_ORANGE).append("Aktywne efekty:").append(ANSI_RESET).append("\n");
            for (StatusEffect effect : effects) {
                sb.append(" - ").append(effect.getType())
                        .append(" (pozostało ").append(effect.getDuration()).append(" tur)\n");
            }
        }

        displayMessage(sb.toString());
    }

    public static void displayGameOver(int currentExplorationTurn, Player player) {
        Art.DrawGameOver();
        System.out.println();
        ConsoleUI.displayRunSummary(player, currentExplorationTurn);
        System.out.println();
        displayMessage(ANSI_RED + "Koniec gry!" + ANSI_RESET);
        displayMessage("Przetrwałeś " + currentExplorationTurn + " tur.");
        displayMessage("Zebrałeś " + player.getInventory().getIngredients().size() + " składników.");
        displayMessage("Dzięki za grę, " + player.getName() + "!");
    }

    // Kolorowe komunikaty
    public static void displayDamage(String message) {
        System.out.println(ANSI_RED + message + ANSI_RESET);
    }

    public static void displayHealing(String message) {
        System.out.println(ANSI_GREEN + message + ANSI_RESET);
    }

    public static void displayInfo(String message) {
        System.out.println(ANSI_YELLOW + message + ANSI_RESET);
    }

    public static void displayMessage(String s) {
        System.out.println(s);
    }

    public static void displayRunSummary(Player player, int currentExplorationTurn) {
        displayInfo("===== Podsumowanie gry =====");
        displayMessage("Bohater: " + player.getName());
        displayMessage("Poziom: " + player.getLevel());
        displayMessage("Przetrwałeś tur: " + currentExplorationTurn);
        displayMessage("Aktualne HP: " + player.getHp() + "/" + player.getMaxHp());
        displayMessage("Aktualna mana: " + player.getMana() + "/" + player.getMaxMana());
        displayMessage("Składniki w ekwipunku: " + player.getInventory().getIngredients().size());
        displayInfo("============================");
    }

    public static void displayTurns(int currentExplorationTurn, int MAX_EXPLORATION_TURNS) {
        displayMessage("Aktualna tura: " + currentExplorationTurn);
        displayMessage("Max tur: " + MAX_EXPLORATION_TURNS);
    }

    public static void displayMenu() {
        displayMessage(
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

    public static void displayRules() {
        displayMessage(
                "ZASADY GRY:\n" +
                        "- Gracz zaczyna z 50 punktami many.\n" +
                        "- Każde zaklęcie kosztuje określoną ilość many.\n" +
                        "- Podczas eksploracji istnieje szansa na spotkanie potwora.\n" +
                        "  Trzeba wtedy walczyć lub próbować uciec — ucieczka nie zawsze się uda.\n" +
                        "- Gracz może tworzyć zaklęcia używając znalezionych receptur.\n" +
                        "  Zaklęcia mają różne efekty na gracza lub wroga.\n" +
                        "- Można też improwizować i próbować stworzyć zaklęcie z dostępnych składników,\n" +
                        "  ale jest ryzyko niepowodzenia i utraty składników.\n" +
                        "Powodzenia w magicznej przygodzie!"
        );
    }

    public static void waitForEnter() {
        System.out.println("Naciśnij Enter, aby kontynuować...");
        Scanner scanner = new Scanner(System.in);
        scanner.nextLine();
    }

    public static void waitForEnterClearAndStart() {
        System.out.println("Wyruszyłeś z wioski, powodzenia!");
        waitForEnter();
        clearConsole();
    }

    public static void clearConsole() {
        for (int i = 0; i < 50; i++) {
            System.out.println();
        }
    }

    public static void displayStatusShort(Player player) {
        StringBuilder sb = new StringBuilder();

        sb.append(ANSI_YELLOW).append("Bohater: ").append(player.getName()).append(ANSI_RESET).append("\n");

        sb.append(ANSI_RED).append("HP: ").append(player.getHp()).append(" / ").append(player.getMaxHp()).append(ANSI_RESET).append("\n");

        sb.append(ANSI_BLUE).append("Mana: ").append(player.getMana()).append(" / ").append(player.getMaxMana()).append(ANSI_RESET).append("\n");

        displayMessage(sb.toString());
    }

    public static void displayStatusBattle(Player player) {
        StringBuilder sb = new StringBuilder();

        sb.append(ANSI_YELLOW).append("Bohater: ").append(player.getName()).append(ANSI_RESET).append("\n");

        sb.append(ANSI_RED).append("HP: ").append(player.getHp()).append(" / ").append(player.getMaxHp()).append(ANSI_RESET).append("\n");

        sb.append(ANSI_BLUE).append("Mana: ").append(player.getMana()).append(" / ").append(player.getMaxMana()).append(ANSI_RESET).append("\n");

        List<StatusEffect> effects = player.getActiveStatusEffects();
        if (effects.isEmpty()) {
            sb.append("Aktywne efekty: brak\n");
        } else {
            sb.append(ANSI_ORANGE).append("Aktywne efekty:").append(ANSI_RESET).append("\n");
            for (StatusEffect effect : effects) {
                sb.append(" - ").append(effect.getType())
                        .append(" (pozostało ").append(effect.getDuration()).append(" tur)\n");
            }
        }

        displayMessage(sb.toString());
    }
}
