package magicznafuzja;

import magicznafuzja.entity.Enemy;
import magicznafuzja.entity.Player;
import magicznafuzja.exploration.ExplorationSystem;
import magicznafuzja.inventory.Inventory;
import magicznafuzja.io.CommandProcessor;
import magicznafuzja.io.ConsoleUI;
import magicznafuzja.magic.CraftingSystem;
import magicznafuzja.magic.Ingredient;
import magicznafuzja.magic.Spell;
import magicznafuzja.util.DataLoader;
import magicznafuzja.util.SaveManager;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

/**
 * Główna klasa gry zarządzająca pętlą rozgrywki
 */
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
        // Wczytujemy najpierw dane, które potrzebne są do konstruktorów poniżej
        List<Spell> spells = dataLoader.loadSpells();
        List<Ingredient> ingredients = dataLoader.loadIngredients();
        List<Enemy> enemies = dataLoader.loadEnemies();

        // Inicjalizacja systemów musi być po wczytaniu danych
        this.craftingSystem = new CraftingSystem(spells, ingredients);

        this.player = new Player("Gracz", 100, 50, 10, 5);
        this.explorationSystem = new ExplorationSystem(player, craftingSystem, enemies);

        // Teraz możemy utworzyć UI i procesor komend
        this.commandProcessor = new CommandProcessor(this, player, explorationSystem, craftingSystem);

        this.currentExplorationTurn = 0;
        this.gameRunning = true;
    }

    /**
     * Główna metoda uruchamiająca grę
     */
    public void run() {
        ConsoleUI.displayWelcomeMessage();
        AskPlayerNameAndWelcome();
        ConsoleUI.displayMenu();
        waitForEnter();
        displayRules();
        waitForEnter();
        giveStartingItems(5);
        waitForEnterClearAndStart();
        //TODO: menu główne: kontynuuj,nowa gra itd.

        // Główna pętla gry
        while (gameRunning) {
            if (currentExplorationTurn >= MAX_EXPLORATION_TURNS) {
                endRun();
                break;
            }

            if (!player.isAlive()) {
                handlePlayerDeath();
                break;
            }

            // Wyświetlenie statusu gry
            ConsoleUI.displayTurns(currentExplorationTurn,MAX_EXPLORATION_TURNS);
            ConsoleUI.displayMessage("Co chcesz zrobić?");

            // Przetwarzanie komendy użytkownika
            commandProcessor.processCommand();
        }

        ConsoleUI.displayGameOver(currentExplorationTurn, player);
    }

    /**
     * Zakończenie aktualnego runu gry
     */
    //TODO: narazie nic nie daje koniec gry.
    //TODO: na koniec gry gracz powinien dostać pochwałę i stworzyć mu się nowy save gdzie wszystkie statystyki się (w tym zapamiętane spelle)
    // tylko ekwipunek i licznik tur sie wyzeruje
    private void endRun() {
        ConsoleUI.displayMessage("Zakończyłeś eksplorację ruin!");
        ConsoleUI.displayRunSummary(player, currentExplorationTurn);
        gameRunning = false;
    }

    /**
     * Obsługa śmierci gracza
     */
    //TODO: może jakieś statystyki czy coś bo tera stypa
    private void handlePlayerDeath() {
        ConsoleUI.displayMessage("Zostałeś pokonany!");
        ConsoleUI.displayMessage("Bohater " + player.getName() + " niestety poległ w walce [^]");
        gameRunning = false;
    }

    /**
     * Inkrementacja licznika tur eksploracji
     */
    public void incrementExplorationTurn() {
        currentExplorationTurn++;
        ConsoleUI.displayMessage("Tura eksploracji: " + currentExplorationTurn + "/" + MAX_EXPLORATION_TURNS);
    }

    /**
     * Zatrzymanie gry
     */
    public void stopGame() {
        gameRunning = false;
    }

    /**
     * Zapisanie stanu gry
     */
    public void saveGame() {
        saveManager.saveGame(this);
        ConsoleUI.displayMessage("Gra została zapisana.");
    }

    /**
     * Wczytanie stanu gry
     */
    public void loadGame() {
        Game loadedGame = saveManager.loadGame();
        if (loadedGame != null) {
            this.player.setMaxHp(loadedGame.player.getMaxHp());
            this.player.setMaxMana(loadedGame.player.getMaxMana());

            this.player.setHp(loadedGame.player.getHp());
            this.player.setMana(loadedGame.player.getMana());

            this.player.setName(loadedGame.player.getName());

            this.player.setAttack(loadedGame.player.getAttack());
            this.player.setDefense(loadedGame.player.getDefense());

            this.player.getInventory().setIngredients(loadedGame.player.getInventory().getIngredients());
            this.player.getSpellBook().setKnownSpells(loadedGame.player.getSpellBook().getKnownSpells());

            this.currentExplorationTurn = loadedGame.currentExplorationTurn;

            ConsoleUI.displayMessage("Gra została wczytana.");
        } else {
            ConsoleUI.displayMessage("Nie udało się wczytać zapisu.");
        }
    }

    public void AskPlayerNameAndWelcome(){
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
        List<Ingredient> allIngredients = craftingSystem.getIngredients();  // Lista wszystkich składników
        if (allIngredients == null || allIngredients.isEmpty()) {
            ConsoleUI.displayMessage("Brak dostępnych składników do rozdania.");
            return;
        }

        // Kopia listy żeby losować bez powtórzeń
        List<Ingredient> ingredientsPool = new ArrayList<>(allIngredients);

        for (int i = 0; i < count && !ingredientsPool.isEmpty(); i++) {
            int index = rng.nextInt(ingredientsPool.size());
            Ingredient chosen = ingredientsPool.remove(index);  // Usuwamy żeby nie dawać dwóch razy tego samego
            player.getInventory().addIngredient(chosen.getName());
        }
    }

    public void displayRules(){
        ConsoleUI.displayMessage(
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

    public static void waitForEnter(){
        System.out.println("Naciśnij Enter, aby kontynuować...");
        Scanner scanner = new Scanner(System.in);
        scanner.nextLine();
    }

    public static void waitForEnterClearAndStart() {
        waitForEnter();
        System.out.println("Wyruszyłeś z wioski, powodzenia!");

        try {
            Thread.sleep(3000);  // 3000 ms = 3 sekundy
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        clearConsole();
    }

    public static void clearConsole() {
            for (int i = 0; i < 50; i++) {
                System.out.println();
            }
        }



    /**
     * Pobranie aktualnego gracza
     */
    public Player getPlayer() {
        return player;
    }

    /**
     * Pobranie aktualnej tury eksploracji
     */
    public int getCurrentExplorationTurn() {
        return currentExplorationTurn;
    }
}