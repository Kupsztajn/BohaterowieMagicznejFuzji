package magicznafuzja.io;

import magicznafuzja.Game;
import magicznafuzja.entity.Player;
import magicznafuzja.exploration.ExplorationSystem;
import magicznafuzja.magic.CraftingSystem;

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

    public void processCommand(String command) {
        String[] parts = command.trim().split("\\s+");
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
