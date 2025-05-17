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
        System.out.println("Witaj w Bohaterach Magicznej Fuzji!");
    }

    public static void displayStatus(Player player) {
        System.out.println("Epickie statystyki");
    }

    public static String getPlayerInput() {
        Scanner scanner = new Scanner(System.in);
        return scanner.nextLine();
    }

    public static void displayGameOver(int currentExplorationTurn, Player player) {
        System.out.println("Game over!");
        System.out.println("Current exploration turn: " + currentExplorationTurn);
        System.out.println("Current player: " + player.getName());
    }

    public static void displayMessage(String s) {
        System.out.println(s);
    }

    public static void displayRunSummary(Player player, int currentExplorationTurn) {
        //TODO: sensowne summary gry
        System.out.println("Current exploration turn: " + currentExplorationTurn);
        System.out.println("Current player: " + player.getName());
    }

    public static void displayTurns(int currentExplorationTurn, int MAX_EXPLORATION_TURNS) {
        System.out.println("Aktualna tura: " + currentExplorationTurn);
        System.out.println("Max tur: " + MAX_EXPLORATION_TURNS);
    }
}
