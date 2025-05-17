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

public class ConsoleUI {
    private final Scanner scanner;
    private Player player;
    private ExplorationSystem explorationSystem;
    private CraftingSystem craftingSystem;
    private List<Spell> allSpells;
    private List<String> allIngredients;


    public ConsoleUI(Player player, ExplorationSystem explorationSystem, CraftingSystem craftingSystem) {
        this.player = player;
        this.explorationSystem = explorationSystem;
        this.craftingSystem = craftingSystem;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Witaj w Bohaterach Magicznej Fuzji!");
        boolean running = true;

        while (running) {
            System.out.print("> ");
            String input = scanner.nextLine().trim();
            String[] parts = input.split(" ");
            String command = parts[0].toLowerCase();

            switch (command) {
                case "explore":
                    boolean continueExploration = explorationSystem.exploreTurn();
                    if (!continueExploration) {
                        // Spotkano wroga - start walki
                        Enemy enemy = explorationSystem.getEncounterGenerator().generateEnemy();
                        CombatSystem combatSystem = new CombatSystem(player, enemy, craftingSystem);
                        combatSystem.startCombat();

                        // Po walce eksploracja wraca do tur, więc nie resetujemy tu
                    }
                    break;

                case "inv":
                    player.getInventory().listIngredients();
                    break;

                case "spells":
                    player.getSpellBook().listSpells();
                    break;

                case "stats":
                    System.out.println("HP: " + player.getHp() + "/" + player.getMaxHp());
                    System.out.println("Mana: " + player.getMana() + "/" + player.getMaxMana());
                    System.out.println("Atak: " + player.getAttack());
                    System.out.println("Obrona: " + player.getDefense());
                    break;

                case "help":
                    System.out.println("Dostępne komendy: explore, inv, spells, stats, help, quit");
                    break;

                case "quit":
                    running = false;
                    System.out.println("Do zobaczenia!");
                    break;

                default:
                    System.out.println("Nieznana komenda. Wpisz 'help' by zobaczyć listę komend.");
                    break;
            }
        }
    }

    public void displayWelcomeMessage() {
        System.out.println("Witaj w Bohaterach Magicznej Fuzji!");
    }

    public void displayStatus(Player player) {
        System.out.println("Epickie statystyki");
    }

    public String getPlayerInput() {
        Scanner scanner = new Scanner(System.in);
        return scanner.nextLine();
    }

    public void displayGameOver(int currentExplorationTurn, Player player) {
        System.out.println("Game over!");
        System.out.println("Current exploration turn: " + currentExplorationTurn);
        System.out.println("Current player: " + player.getName());
    }

    public void displayMessage(String s) {
        System.out.println(s);
    }

    public void displayRunSummary(Player player, int currentExplorationTurn) {
        //TODO: sensowne summary gry
        System.out.println("Current exploration turn: " + currentExplorationTurn);
        System.out.println("Current player: " + player.getName());
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    public void displayTurns(int currentExplorationTurn, int MAX_EXPLORATION_TURNS) {
        System.out.println("Aktualna tura: " + currentExplorationTurn);
        System.out.println("Max tur: " + MAX_EXPLORATION_TURNS);
    }
}
