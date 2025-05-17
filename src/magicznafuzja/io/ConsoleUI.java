package magicznafuzja.io;

import magicznafuzja.entity.Player;
import magicznafuzja.entity.Enemy;
import magicznafuzja.combat.CombatSystem;
import magicznafuzja.exploration.ExplorationSystem;
import magicznafuzja.magic.CraftingSystem;
import magicznafuzja.magic.Spell;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public final class ConsoleUI {

    public static void displayWelcomeMessage() {
        ConsoleUI.displayMessage("Witaj w Bohaterach Magicznej Fuzji!");
    }

    public static void displayStatus(Player player) {
        ConsoleUI.displayMessage("Epickie statystyki");
    }

    public static String getPlayerInput() {
        Scanner scanner = new Scanner(System.in);
        return scanner.nextLine();
    }

    public static void displayGameOver(int currentExplorationTurn, Player player) {
        ConsoleUI.displayMessage("Game over!");
        ConsoleUI.displayMessage("Current exploration turn: " + currentExplorationTurn);
        ConsoleUI.displayMessage("Current player: " + player.getName());
    }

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
}
