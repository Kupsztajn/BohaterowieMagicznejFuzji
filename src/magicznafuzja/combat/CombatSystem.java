package magicznafuzja.combat;

import magicznafuzja.entity.Player;
import magicznafuzja.entity.Enemy;
import magicznafuzja.exploration.ExplorationSystem;
import magicznafuzja.io.ConsoleUI;
import magicznafuzja.magic.CraftingSystem;
import magicznafuzja.magic.Spell;
import magicznafuzja.magic.SpellBook;

import java.io.Console;
import java.util.*;

public class CombatSystem {
    private final Random rng;
    private Player player;
    private Enemy enemy;
    private Scanner scanner;
    private CraftingSystem craftingSystem;
    private boolean runAway;

    public CombatSystem(Player player, Enemy enemy, CraftingSystem craftingSystem) {
        this.player = player;
        this.enemy = enemy;
        this.craftingSystem = craftingSystem;
        this.scanner = new Scanner(System.in);
        this.rng = new Random();
        this.runAway = false;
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

    public void startCombat() {
        System.out.println("Rozpoczyna się walka z " + enemy.getName() + "!");
        while (player.getHp() > 0 && enemy.getHp() > 0 && !runAway) {
            playerTurn();
            if (enemy.getHp() <= 0) {
                ConsoleUI.displayMessage("Pokonałeś przeciwnika!");
                int count = rng.nextInt(5) + 2;
                ConsoleUI.displayMessage("Otwierasz skrzynię i znajdujesz składniki:");
                for (int i = 0; i < count; i++) {
                    String ingredient = craftingSystem.getRandomIngredient(rng);
                    player.getInventory().addIngredient(ingredient);
                }
                break;
            }
            if (runAway) {break;}
            enemyTurn();
            if (player.getHp() <= 0) {
                ConsoleUI.displayMessage("Przegrałeś walkę...");
            }
        }
    }

    private void playerTurn() {
        ConsoleUI.displayMessage("Twoja tura. Komendy: hit, run, cast, improvise, rest");
        String input = scanner.nextLine();
        String[] parts = input.split(" ");

        switch (parts[0].toLowerCase()) {
            case "hit":
                int damage = player.getAttack() - enemy.getDefense() / 2;
                enemy.takeDamage(damage);
                break;

            case "run":
                if (Math.random() < 0.5) {
                    ConsoleUI.displayMessage("Uciekłeś z walki!");
                    runAway = true;
                } else {
                    ConsoleUI.displayMessage("Nie udało się uciec! Wróg wykorzystuje okazję!");
                    enemyTurn();
                }
                break;

            case "cast":
                player.getSpellBook().listSpells();
                ConsoleUI.displayMessage("Podaj nazwę zaklęcia.");
                input = scanner.nextLine();
                parts = input.split(" ");

                if (parts.length < 2) {
                    ConsoleUI.displayMessage("Podaj nazwę zaklęcia.");
                    break;
                }
                String spellName = input; // wyciągamy nazwę czaru
                castSpell(spellName);
                break;

            case "improvise":
                player.getInventory().listIngredients();
                ConsoleUI.displayMessage("Podaj indeksy przedmiotów.");
                input = scanner.nextLine();
                parts = input.split(" ");

                List<Integer> idx = parseIndices(parts);
                if (idx != null)
                    craftingSystem.improviseInCombat(idx, player, enemy);
                break;

            case "rest":
                int regeneratedMana = (int)(player.getMana() + player.getMana() * 0.1);
                player.setMana(regeneratedMana);

                int regeneratedHp = (int)(player.getHp() + player.getHp() * 0.1);
                player.setHp(regeneratedHp);

                ConsoleUI.displayMessage("Odpoczywasz i regenerujesz trochę zdrowia oraz many.");
                break;


            default:
                ConsoleUI.displayMessage("Nieznana komenda.");
                break;
        }
    }

    private void castSpell(String spellName) {
        SpellBook spellBook = player.getSpellBook();
        if (!spellBook.knowsSpell(spellName)) {
            ConsoleUI.displayMessage("Nie znasz tego zaklęcia.");
            return;
        }
        Spell spell = spellBook.getSpellByName(spellName);
        if (!player.useMana(spell.getManaCost())) {
            return; // brak many
        }
        System.out.println("Rzucasz zaklęcie: " + spell.getName());

        // Prosty efekt czaru - ujemne power to leczenie, dodatnie to obrażenia
        if (spell.getPower() > 0) {
            enemy.takeDamage(spell.getPower());
        } else if (spell.getPower() < 0) {
            player.heal(-spell.getPower());
        }
        // TODO: dodaj efekty statusowe, manyRestore, hpCost itp.
    }

    private void improviseSpell(String[] parts) {
        List<String> invIngredients = player.getInventory().getIngredients();
        if (parts.length < 2) {
            ConsoleUI.displayMessage("Podaj indeksy składników do improwizacji.");
            return;
        }

        // Pobieramy składniki na podstawie indeksów podanych przez użytkownika
        try {
            List<String> ingredientsToUse = new ArrayList<>();
            for (int i = 1; i < parts.length; i++) {
                int index = Integer.parseInt(parts[i]);
                if (index < 0 || index >= invIngredients.size()) {
                    System.out.println("Nieprawidłowy indeks składnika: " + index);
                    return;
                }
                ingredientsToUse.add(invIngredients.get(index));
            }
            Optional<Spell> craftedSpell = craftingSystem.craft(ingredientsToUse);
            if (craftedSpell.isPresent()) {
                Spell spell = craftedSpell.get();
                int damage = (int)(spell.getPower() * 1.5); // +50% obrażeń przy improwizacji
                if (!player.useMana(spell.getManaCost())) return;
                enemy.takeDamage(damage);
                System.out.println("Udało się improwizować zaklęcie " + spell.getName() + " i zadać " + damage + " obrażeń!");
                // Odkrywa nowe zaklęcie
                if (!player.getSpellBook().knowsSpell(spell.getName())) {
                    player.getSpellBook().discover(spell);
                }
                // Usuwamy składniki z ekwipunku
                for (String ingr : ingredientsToUse) {
                    player.getInventory().removeIngredient(ingr);
                }
            } else {
                ConsoleUI.displayMessage("Improwizacja nie powiodła się! Otrzymujesz 5 obrażeń.");
                player.takeDamage(5);
                // Usuwamy składniki
                for (String ingr : ingredientsToUse) {
                    player.getInventory().removeIngredient(ingr);
                }
            }
        } catch (NumberFormatException e) {
            ConsoleUI.displayMessage("Indeksy składników muszą być liczbami.");
        }
    }

    private void enemyTurn() {
        // Przetwarzamy efekty statusowe przeciwnika
        enemy.processStatusEffects();

        if (enemy.getHp() <= 0) return;

        // Prosta logika ataku przeciwnika
        int damage = enemy.getAttack() - player.getDefense() / 2;
        if (damage < 0) damage = 0;
        System.out.println(enemy.getName() + " atakuje i zadaje " + damage + " obrażeń!");
        player.takeDamage(damage);
    }
}
