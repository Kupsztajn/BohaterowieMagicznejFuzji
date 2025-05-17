package magicznafuzja.util;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import magicznafuzja.entity.Enemy;
import magicznafuzja.magic.Ingredient;
import magicznafuzja.magic.Spell;

import java.io.InputStream;
import java.util.List;

public class DataLoader {
    private final ObjectMapper objectMapper = new ObjectMapper();

    // Zakładam, że pliki JSON są w resources: spells.json, ingredients.json

    public List<Spell> loadSpells() {
        try (InputStream is = getClass().getClassLoader().getResourceAsStream("magicznafuzja/resources/spells.json")) {
            if (is == null) {
                throw new RuntimeException("Nie znaleziono pliku spells.json w resources!");
            }
            return objectMapper.readValue(is, new TypeReference<List<Spell>>() {});
        } catch (Exception e) {
            e.printStackTrace();
            return List.of(); // pusty zwrot w razie błędu
        }
    }

    public List<Ingredient> loadIngredients() {
        try (InputStream is = getClass().getClassLoader().getResourceAsStream("magicznafuzja/resources/ingredients.json")) {
            if (is == null) {
                throw new RuntimeException("Nie znaleziono pliku ingredients.json w resources!");
            }
            return objectMapper.readValue(is, new TypeReference<List<Ingredient>>() {});
        } catch (Exception e) {
            e.printStackTrace();
            return List.of();
        }
    }

    public List<Enemy> loadEnemies() {
        try (InputStream is = getClass().getClassLoader().getResourceAsStream("magicznafuzja/resources/enemies.json")) {
            if (is == null) {
                throw new RuntimeException("Nie znaleziono pliku enemies.json w resources!");
            }
            return objectMapper.readValue(is, new TypeReference<List<Enemy>>() {});
        } catch (Exception e) {
            throw new RuntimeException("Błąd podczas wczytywania enemies.json: " + e.getMessage(), e);
        }
    }
}
