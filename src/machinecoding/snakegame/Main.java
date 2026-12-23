package machinecoding.snakegame;

import machinecoding.snakegame.entities.Direction;
import machinecoding.snakegame.entities.Game;

public class Main {
    public static void main(String[] args) {
        Game game = new Game(100, 100);
        game.moveSnake(Direction.RIGHT);
        game.moveSnake(Direction.UP);
        game.moveSnake(Direction.LEFT);
        game.moveSnake(Direction.DOWN);
    }
}
