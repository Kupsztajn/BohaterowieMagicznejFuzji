package magicznafuzja.util;

import com.fasterxml.jackson.databind.ObjectMapper;
import magicznafuzja.Game;
import magicznafuzja.entity.Player;

import java.io.File;

public class SaveManager {
    private final ObjectMapper objectMapper = new ObjectMapper();

    public void saveGame(Game game) {
        try {
            objectMapper.writeValue(new File("gameSave"), game);
            System.out.println("Zapisano stan gry.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Game loadGame() {
        try {
            return objectMapper.readValue(new File("gameSave"), Game.class);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
