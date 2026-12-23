package machinecoding.snakegame.entities;

public enum Direction {
    LEFT(0, -1),
    RIGHT(0, 1),
    UP(-1, 0),
    DOWN(1, 0);

    int X,Y;

    Direction(int x, int y) {
        this.X = x;
        this.Y = y;
    }
}
