package Game;

import java.util.Random;

public class GameLogic {
    private static final Random random = new Random();

    // Devuelve un número aleatorio entre 1 y 10
    public static int getOvniCount() {
        return random.nextInt(10) + 1;
    }
}


