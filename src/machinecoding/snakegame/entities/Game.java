package machinecoding.snakegame.entities;

/**
 *
 * 1. Move a Snake in a 2D grid with wrap-around behavior.
 * 2. The Snake can move in four directions: UP, DOWN, LEFT, RIGHT
 * 3. The Snake's body is represented as a Deque of coordinates, and a Set is used to track the occupied positions for efficient collision detection.
 * 4. The Snake's length can be retrieved, and it can move in the specified direction while checking for collisions with itself.
 */

public class Game {
    private Snake snake;
    int m, n;

    public Game(int m, int n) {
        this.m = m;
        this.n = n;
        this.snake = new Snake();
    }

    public void moveSnake(Direction direction) {
        snake.move(direction, m, n);
    }
}
