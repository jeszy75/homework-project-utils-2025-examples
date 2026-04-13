package games.nim;

import game.console.Game;

/**
 * Conducts a nim game on the console.
 */
public class ConsoleGame {

    static void main() {
        var state = new NimState(10, 3);
        var game = new Game<>(state, Integer::parseInt);
        game.start();
    }

}
