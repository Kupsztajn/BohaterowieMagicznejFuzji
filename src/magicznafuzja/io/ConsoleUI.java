package magicznafuzja.io;

import magicznafuzja.entity.Player;

public final class ConsoleUI {

    //TODO: naprawić to żeby było coś sensownego może zasady?
    public static void displayWelcomeMessage() {
        ConsoleUI.displayMessage("Witaj w Bohaterach Magicznej Fuzji!");
    }

    //TODO: naprawić to żeby było coś sensownego
    public static void displayStatus(Player player) {
        ConsoleUI.displayMessage("Epickie statystyki");
    }

    //TODO: naprawić to żeby było coś sensownego
    public static void displayGameOver(int currentExplorationTurn, Player player) {
        ConsoleUI.displayMessage("Game over!");
        ConsoleUI.displayMessage("Current player: " + player.getName());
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
}
