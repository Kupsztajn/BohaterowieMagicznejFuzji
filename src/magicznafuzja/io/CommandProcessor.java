package magicznafuzja.io;

import magicznafuzja.Game;
import magicznafuzja.entity.Player;
import magicznafuzja.exploration.ExplorationSystem;
import magicznafuzja.magic.CraftingSystem;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CommandProcessor {
    private final Game game;
    private Player player;
    private final ExplorationSystem explorationSystem;
    private final CraftingSystem craftingSystem;

    public CommandProcessor(Game game, Player player, ExplorationSystem explorationSystem,
                            CraftingSystem craftingSystem) {
        this.game = game;
        this.player = player;
        this.explorationSystem = explorationSystem;
        this.craftingSystem = craftingSystem;
    }

    private List<Integer> parseIndices(String[] parts) {
        if (parts.length < 2) {
            ConsoleUI.displayMessage("Podaj indeksy składników, np. 0 1");
            return null;
        }
        List<Integer> idx = new ArrayList<>();
        try {
            for (int i = 0; i < parts.length; i++) {
                idx.add(Integer.parseInt(parts[i]));
            }
            return idx;
        } catch (NumberFormatException e) {
            ConsoleUI.displayMessage("Indeksy muszą być liczbami całkowitymi.");
            return null;
        }
    }

    public void processCommand() {
        Scanner scanner = new Scanner(System.in);
        String input = scanner.nextLine();
        String[] parts = input.split(" ");

        if (parts.length == 0 || parts[0].isEmpty()) {
            ConsoleUI.displayMessage("Nie podano komendy.");
            return;
        }

        String cmd = parts[0].toLowerCase();

        switch (cmd) {
            case "explore":
                explorationSystem.exploreTurn();
                game.incrementExplorationTurn();
                ConsoleUI.displayMessage("Mija jedna tura.");
                break;

            case "inv":
                player.getInventory().listIngredients();
                break;

            case "spells":
                player.getSpellBook().listSpells();
                break;

            case "cast":
                //TODO: dodanie możliwości rzucania na siebie zaklęć poza walką, np. leczenie

                break;

            case "rest":
                player.regenMana((int)(player.getMaxMana() * 0.5));

                player.heal((int)(player.getMaxHp() * 0.5));

                ConsoleUI.displayMessage("Odpoczywasz i regenerujesz sporo zdrowia oraz many.");
                ConsoleUI.displayMessage("Mija jedna tura.");
                break;

            case "craft":
                player.getInventory().listIngredients();
                ConsoleUI.displayMessage("Podaj indeksy przedmiotów.");
                input = scanner.nextLine();
                parts = input.split(" ");

                List<Integer> idx = parseIndices(parts);
                if (idx != null)
                    craftingSystem.craftOutsideCombat(idx, player);
                break;


            case "stats":
                //TODO: wyświetlanie wyniku, score, hp, mana itp.
                ConsoleUI.displayStatus(player);
                break;

            case "save":
                game.saveGame();
                break;

            case "load":
                game.loadGame();
                break;

            case "quit":
                ConsoleUI.displayMessage("Zakończono grę.");
                game.stopGame();
                break;

            case "help":
                ConsoleUI.displayMessage("dostępne komendy:");
                ConsoleUI.displayMessage("quit");
                ConsoleUI.displayMessage("load");
                ConsoleUI.displayMessage("save");
                ConsoleUI.displayMessage("stats");
                ConsoleUI.displayMessage("spells");
                ConsoleUI.displayMessage("cast");
                ConsoleUI.displayMessage("rest");
                ConsoleUI.displayMessage("craft");
                ConsoleUI.displayMessage("inv");
                ConsoleUI.displayMessage("explore");
                break;

            default:
                ConsoleUI.displayMessage("Nieznana komenda: " + cmd);
                break;
        }
    }

    public void setPlayer(Player player) {
        this.player = player;
    }
}
