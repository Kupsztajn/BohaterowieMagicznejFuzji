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
    private final ConsoleUI ui;

    public CommandProcessor(Game game, Player player, ExplorationSystem explorationSystem,
                            CraftingSystem craftingSystem, ConsoleUI ui) {
        this.game = game;
        this.player = player;
        this.explorationSystem = explorationSystem;
        this.craftingSystem = craftingSystem;
        this.ui = ui;
    }

    public void processCommand(String command) {
        String[] parts = command.trim().split("\\s+");
        if (parts.length == 0 || parts[0].isEmpty()) {
            ui.displayMessage("Nie podano komendy.");
            return;
        }

        String cmd = parts[0].toLowerCase();

        switch (cmd) {
            case "explore":
                boolean continueExploration = explorationSystem.exploreTurn();
                if (continueExploration) {
                    game.incrementExplorationTurn();
                    ui.displayMessage("Mija jedna tura.");
                } else {
                    // Eksploracja przerwana (np. walka)
                }
                break;

            case "inv":
                player.getInventory().listIngredients();
                break;

            case "spells":
                player.getSpellBook().listSpells();
                break;

            case "stats":
                //TODO: wyświetlanie wyniku, score, hp, mana itp.
                ui.displayStatus(player);
                break;

            case "save":
                game.saveGame();
                break;

            case "load":
                game.loadGame();
                break;

            case "quit":
                ui.displayMessage("Zakończono grę.");
                game.stopGame();
                break;

            case "help":
                ui.displayMessage("dostępne komendy:");
                ui.displayMessage("quit");
                ui.displayMessage("load");
                ui.displayMessage("save");
                ui.displayMessage("stats");
                ui.displayMessage("spells");
                ui.displayMessage("inv");
                ui.displayMessage("explore");
                break;

            default:
                ui.displayMessage("Nieznana komenda: " + cmd);
                break;
        }
    }

    public void setPlayer(Player player) {
        this.player = player;
    }
}
