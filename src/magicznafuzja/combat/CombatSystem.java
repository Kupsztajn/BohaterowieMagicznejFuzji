package magicznafuzja.combat;

import magicznafuzja.entity.Player;
import magicznafuzja.entity.Enemy;
import magicznafuzja.io.ConsoleUI;
import magicznafuzja.magic.CraftingSystem;
import magicznafuzja.magic.Spell;
import magicznafuzja.magic.SpellBook;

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

    private boolean isFrozen(Combatant combatant) {
        return combatant.getActiveStatusEffects().stream()
                .anyMatch(e -> e.getType() == StatusEffectType.FREEZE);
    }

    private boolean skipTurnDueToFreeze(Combatant combatant) {
        if (isFrozen(combatant)) {
            ConsoleUI.displayMessage(combatant.getName() + " jest zamrożony i traci turę!");
            // Process status effects to decrement freeze duration
            combatant.processStatusEffects();
            return true;
        }
        return false;
    }

    private boolean isBlind(Combatant combatant) {
        return combatant.getActiveStatusEffects().stream()
                .anyMatch(e -> e.getType() == StatusEffectType.BLINDNESS);
    }

    private boolean isWeak(Combatant combatant) {
        return combatant.getActiveStatusEffects().stream()
                .anyMatch(e -> e.getType() == StatusEffectType.WEAKNESS);
    }

    public void startCombat() {
        System.out.println("Rozpoczyna się walka z " + enemy.getName() + "!");
        while (player.getHp() > 0 && enemy.getHp() > 0 && !runAway) {
            playerTurn();
            if (enemy.getHp() <= 0) {
                ConsoleUI.displayMessage("Pokonałeś przeciwnika!");

                // Dodajemy XP po pokonaniu przeciwnika
                int xpReward = enemy.getXpReward();
                player.getProgressionSystem().addXp(xpReward);

                int count = rng.nextInt(5) + 2;
                ConsoleUI.displayMessage("Otwierasz skrzynię i znajdujesz składniki:");
                for (int i = 0; i < count; i++) {
                    String ingredient = craftingSystem.getRandomIngredient(rng);
                    player.getInventory().addIngredient(ingredient);
                }
                break;
            }
            if (runAway) {
                break;
            }
            enemyTurn();
            if (player.getHp() <= 0) {
                ConsoleUI.displayMessage("Przegrałeś walkę...");
            }
        }
        player.removeAllStatusEffects();
    }

    private void playerTurn() {
        ConsoleUI.displayMessage("\n--- Twoja tura ---");
        ConsoleUI.displayStatusColored(player);
        ConsoleUI.displayMessage(enemy.getName() + " HP: " + enemy.getHp() + "/" + enemy.getMaxHp());

        if (skipTurnDueToFreeze(player)) {
            // Status effects already processed in skipTurnDueToFreeze
            return;
        }

        ConsoleUI.displayMessage("Komendy: hit, run, cast, improvise, rest");
        String input = scanner.nextLine();
        String[] parts = input.split(" ");
        String spellName = null;

        switch (parts[0].toLowerCase()) {
            case "hit":
                if (isBlind(player)) {
                    if (rng.nextDouble() < 0.5) {
                        ConsoleUI.displayMessage("Jesteś oślepiony i pudłujesz!");
                        break;
                    }
                }

                int baseDamage = player.getAttack() - enemy.getDefense() / 2;
                double modifier = 1.0;

                if (isWeak(player)) {
                    modifier = 0.75;
                    ConsoleUI.displayMessage("Jesteś osłabiony, twoje obrażenia są zmniejszone!");
                }

                if (isWeak(enemy)) {
                    modifier *= 1.25;
                    ConsoleUI.displayMessage("Wróg jest osłabiony, obrażenia zwiększone!");
                }

                int damage = Math.max(0, (int)(baseDamage * modifier));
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
                spellName = input;
                castSpell(spellName, player.getSpellDamageMultiplier());
                break;

            case "improvise":
                player.getInventory().listIngredients();
                ConsoleUI.displayMessage("Podaj indeksy przedmiotów.");
                input = scanner.nextLine();
                parts = input.split(" ");

                List<Integer> idx = parseIndices(parts);
                if (idx != null) {
                    spellName = craftingSystem.improviseInCombat(idx, player, enemy);
                    if (spellName != null) castSpell(spellName, player.getSpellDamageMultiplier() * 1.5);
                }
                break;

            case "rest":
                int regeneratedMana = Math.min(player.getMaxMana(), (int)(player.getMana() + player.getMaxMana() * 0.2));
                player.setMana(regeneratedMana);

                int regeneratedHp = Math.min(player.getMaxHp(), (int)(player.getHp() + player.getMaxHp() * 0.2));
                player.setHp(regeneratedHp);

                ConsoleUI.displayMessage("Odpoczywasz i regenerujesz trochę zdrowia oraz many.");
                break;

            default:
                ConsoleUI.displayMessage("Nieznana komenda.");
                break;
        }

        // Process status effects at the end of turn
        player.processStatusEffects();
    }

    private void castSpell(String spellName, Double damageMultiplier) {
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

        if (spell.getPower() > 0) {
            if (isBlind(player)) {
                if (rng.nextDouble() < 0.5) {
                    ConsoleUI.displayMessage("Jesteś oślepiony i zaklęcie nie trafia!");
                    return;
                }
            }

            if (isWeak(player)) {
                damageMultiplier *= 0.75;
                ConsoleUI.displayMessage("Jesteś osłabiony, moc zaklęcia jest zmniejszona!");
            }

            if (Objects.equals(enemy.getElementalWeakness(), spell.getElement())) {
                ConsoleUI.displayMessage("To zaklęcie jest niezwykle efektywne!");
                damageMultiplier += 0.5;
            }
            if (Objects.equals(enemy.getElementalResistance(), spell.getElement())) {
                ConsoleUI.displayMessage("To zaklęcie jest mało efektywne.");
                damageMultiplier -= 0.5;
            }
            damageMultiplier = Math.max(0, damageMultiplier);
            enemy.takeDamage((int) (spell.getPower() * damageMultiplier));

            if (spell.getSpellStatusEffect() != null && rng.nextInt(100) + 1 < 85 && enemy.getActiveStatusEffects().stream()
                    .noneMatch(e -> e.getType() == spell.getSpellStatusEffect().getType())) {
                enemy.addStatusEffect(spell.getSpellStatusEffect());
            }
        }
        if (spell.getPower() < 0) {
            player.heal((int) (-spell.getPower() * damageMultiplier));
        }
        if (spell.getManaCost() < 0) {
            player.regenMana((int) (-spell.getManaCost() * damageMultiplier));
        }
    }

    private void enemyTurn() {
        ConsoleUI.displayMessage("\n--- Tura przeciwnika ---");
        ConsoleUI.displayMessage(enemy.getName() + " HP: " + enemy.getHp() + "/" + enemy.getMaxHp());

        if (skipTurnDueToFreeze(enemy)) {
            // Status effects already processed in skipTurnDueToFreeze
            return;
        }

        if (enemy.getHp() <= 0) return;

        if (isBlind(enemy)) {
            if (rng.nextDouble() < 0.5) {
                System.out.println(enemy.getName() + " jest oślepiony i pudłuje!");
                // Still process status effects even if the attack misses
                enemy.processStatusEffects();
                return;
            }
        }

        int baseDamage = enemy.getAttack() - player.getDefense() / 2;
        double modifier = 1.0;

        if (isWeak(enemy)) {
            modifier *= 0.75;
            ConsoleUI.displayMessage(enemy.getName() + " jest osłabiony, jego obrażenia są zmniejszone!");
        }

        if (isWeak(player)) {
            modifier *= 1.25;
            ConsoleUI.displayMessage("Jesteś osłabiony, otrzymujesz więcej obrażeń!");
        }

        int damage = Math.max(0, (int)(baseDamage * modifier));
        System.out.println(enemy.getName() + " atakuje i zadaje " + damage + " obrażeń!");
        player.takeDamage(damage);

        if (enemy.getAttackStatusEffect() != null && rng.nextInt(100) + 1 < 25 && player.getActiveStatusEffects().stream()
                .noneMatch(e -> e.getType() == enemy.getAttackStatusEffect().getType())) {
            player.addStatusEffect(enemy.getAttackStatusEffect());
        }

        // Process status effects at the end of turn
        enemy.processStatusEffects();
    }
}
