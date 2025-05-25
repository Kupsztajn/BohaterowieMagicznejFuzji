package magicznafuzja;

import magicznafuzja.combat.StatusEffect;
import magicznafuzja.entity.Enemy;
import magicznafuzja.entity.Player;
import magicznafuzja.exploration.ExplorationSystem;
import magicznafuzja.inventory.Inventory;
import magicznafuzja.io.CommandProcessor;
import magicznafuzja.io.ConsoleUI;
import magicznafuzja.magic.CraftingSystem;
import magicznafuzja.magic.Ingredient;
import magicznafuzja.magic.Spell;
import magicznafuzja.progression.ProgressionSystem;
import magicznafuzja.util.DataLoader;
import magicznafuzja.util.SaveManager;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Game {
    private final Random rng;
    private Player player;
    private final CommandProcessor commandProcessor;
    private final ExplorationSystem explorationSystem;
    private final CraftingSystem craftingSystem;
    private final SaveManager saveManager;

    private int currentExplorationTurn;
    private static final int MAX_EXPLORATION_TURNS = 20;
    private boolean gameRunning;

    public Game() {
        this.rng = new Random();
        this.saveManager = new SaveManager();

        DataLoader dataLoader = new DataLoader();
        List<Spell> spells = dataLoader.loadSpells();
        List<Ingredient> ingredients = dataLoader.loadIngredients();
        List<Enemy> enemies = dataLoader.loadEnemies();

        this.craftingSystem = new CraftingSystem(spells, ingredients);

        this.player = new Player("Gracz", 100, 50, 10, 5);
        this.explorationSystem = new ExplorationSystem(player, craftingSystem, enemies);

        this.commandProcessor = new CommandProcessor(this, player, explorationSystem, craftingSystem);

        this.currentExplorationTurn = 0;
        this.gameRunning = true;
    }

    public void run() {
        ConsoleUI.displayWelcomeMessage();

        while (true) {
            Scanner scanner = new Scanner(System.in);
            ConsoleUI.displayMessage("Czy chcesz wczytać ostatni zapis? (tak/nie)");
            System.out.print("> ");
            String choice = scanner.nextLine().trim().toLowerCase();
            if (choice.equals("tak") || choice.equals("t")) {
                loadGame();
                break;
            } else if (choice.equals("nie")) {
                AskPlayerNameAndWelcome();
                ConsoleUI.displayMenu();
                ConsoleUI.waitForEnter();
                ConsoleUI.displayRules();
                ConsoleUI.waitForEnter();
                giveStartingItems(5);
                ConsoleUI.waitForEnterClearAndStart();
                break;
            } else {
                ConsoleUI.displayMessage("Wpisano niepoprawne dane!");
            }
        }

        while (gameRunning) {
            if (currentExplorationTurn >= MAX_EXPLORATION_TURNS) {
                endRun();
                break;
            }

            if (!player.isAlive()) {
                handlePlayerDeath();
                break;
            }

            ConsoleUI.displayStatusShort(player);
            ConsoleUI.displayTurns(currentExplorationTurn, MAX_EXPLORATION_TURNS);
            ConsoleUI.displayMessage("Co chcesz zrobić?");

            commandProcessor.processCommand();
        }

        ConsoleUI.displayGameOver(currentExplorationTurn, player);
    }

    private void endRun() {
        ConsoleUI.displayMessage("GRATULACJE BOHATERZE, zakończyłeś eksplorację ruin!");
        //ConsoleUI.displayRunSummary(player, currentExplorationTurn);
        saveWhenWin();
        ConsoleUI.displayMessage("Wszystkie twoje przedmioty i progress postaci został zapisany.");
        ConsoleUI.displayMessage("Teraz możesz rozpocząć nową grę zachowując wszystkie twoje umiejętności i ekwipunek");
        gameRunning = false;
    }

    public void saveWhenWin() {
        int prevTurn = this.currentExplorationTurn;
        int prevHp   = this.player.getHp();
        int prevMana = this.player.getMana();
        List<StatusEffect> prevEffects = new ArrayList<>(this.player.getActiveStatusEffects());

        try {
            this.currentExplorationTurn = 0;
            this.player.setHp(this.player.getMaxHp());
            this.player.removeAllStatusEffects();
            this.player.setMana(this.player.getMaxMana());

            saveGame();
        } finally {
            this.currentExplorationTurn = prevTurn;
            this.player.setHp(prevHp);
            this.player.getActiveStatusEffects().addAll(prevEffects);
            this.player.setMana(prevMana);
        }
    }

    private void handlePlayerDeath() {
        ConsoleUI.displayMessage("Zostałeś pokonany!");
        ConsoleUI.displayMessage("Bohater " + player.getName() + " niestety poległ w walce [*]");
        ConsoleUI.displayRunSummary(player, currentExplorationTurn);
        gameRunning = false;
    }

    public void incrementExplorationTurn() {
        currentExplorationTurn++;
        ConsoleUI.displayMessage("Tura eksploracji: " + currentExplorationTurn + "/" + MAX_EXPLORATION_TURNS);
    }

    public void stopGame() {
        gameRunning = false;
    }

    public void saveGame() {
        saveManager.saveGame(this);
        ConsoleUI.displayMessage("Gra została zapisana.");
    }

    public void loadGame() {
        Game loadedGame = saveManager.loadGame();
        if (loadedGame != null && isValidSave(loadedGame)) {
            this.player = loadedGame.player;
            this.currentExplorationTurn = loadedGame.currentExplorationTurn;
            this.player.setProgressionSystem(new ProgressionSystem(this.player));
            this.explorationSystem.setPlayer(this.player);
            this.commandProcessor.setPlayer(this.player);

            ConsoleUI.displayMessage("Gra została wczytana.");
        } else {
            ConsoleUI.displayMessage("Nie udało się wczytać zapisu lub zapis jest niepoprawny.");
            ConsoleUI.displayMessage("Rozpoczynasz nową grę...");
            AskPlayerNameAndWelcome();
            ConsoleUI.displayMenu();
            ConsoleUI.waitForEnter();
            ConsoleUI.displayRules();
            ConsoleUI.waitForEnter();
            giveStartingItems(5);
            ConsoleUI.waitForEnterClearAndStart();
        }
    }


    public void AskPlayerNameAndWelcome() {
        ConsoleUI.displayMessage("Podaj imie bohatera");
        System.out.print("> ");
        Scanner scanner = new Scanner(System.in);
        String playerName = scanner.nextLine();

        if (playerName.isEmpty()) {
            ConsoleUI.displayMessage("Nie podano komendy.");
            return;
        }
        player.setName(playerName);
        ConsoleUI.displayMessage("Witaj bohaterze " + player.getName() + " ! Zaczynamy podróż!");
    }

    private void giveStartingItems(int count) {
        ConsoleUI.displayMessage("Zabierasz z wioski, z której rozpoczynasz eksploracje, kilka skladnikow do zaklec:");
        List<Ingredient> allIngredients = craftingSystem.getIngredients();
        if (allIngredients == null || allIngredients.isEmpty()) {
            ConsoleUI.displayMessage("Brak dostępnych składników do rozdania.");
            return;
        }

        List<Ingredient> ingredientsPool = new ArrayList<>(allIngredients);

        for (int i = 0; i < count && !ingredientsPool.isEmpty(); i++) {
            int index = rng.nextInt(ingredientsPool.size());
            Ingredient chosen = ingredientsPool.remove(index);
            player.getInventory().addIngredient(chosen.getName());
        }
    }

    private boolean isValidSave(Game loadedGame) {
        if (loadedGame.player == null) {
            ConsoleUI.displayMessage("Błąd: Brak danych gracza w zapisie.");
            return false;
        }

        if (loadedGame.player.getName() == null || loadedGame.player.getName().trim().isEmpty()) {
            ConsoleUI.displayMessage("Błąd: Brak imienia gracza w zapisie.");
            return false;
        }

        if (loadedGame.player.getMaxHp() <= 0 || loadedGame.player.getMaxMana() <= 0) {
            ConsoleUI.displayMessage("Błąd: Niepoprawne statystyki gracza w zapisie.");
            return false;
        }

        if (loadedGame.currentExplorationTurn < 0 || loadedGame.currentExplorationTurn > MAX_EXPLORATION_TURNS) {
            ConsoleUI.displayMessage("Błąd: Niepoprawna tura eksploracji w zapisie.");
            return false;
        }

        if (loadedGame.player.getInventory() == null) {
            ConsoleUI.displayMessage("Błąd: Brak ekwipunku gracza w zapisie.");
            return false;
        }

        // Wszystkie sprawdzenia przeszły pomyślnie
        return true;
    }

    public Player getPlayer() {
        return player;
    }

    public int getCurrentExplorationTurn() {
        return currentExplorationTurn;
    }
}
