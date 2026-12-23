package machinecoding.snakegame.entities;

import java.util.Deque;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Set;

public class Snake {
    Deque<int[]> snakeBody;
    Set<String> snakeBodySet ;

    public Snake() {
        this.snakeBody = new LinkedList<>();
        this.snakeBody.addFirst(new int[]{0, 0});
        this.snakeBody.addFirst(new int[]{0, 1});
        this.snakeBody.addFirst(new int[]{0, 2});
        this.snakeBody.addFirst(new int[]{0, 3});

        this.snakeBodySet = new HashSet<>();
        this.snakeBodySet.add("0,0");
        this.snakeBodySet.add("0,1");
        this.snakeBodySet.add("0,2");
        this.snakeBodySet.add("0,3");
    }

    public int getSnakeLength() {
        return snakeBody.size();
    }

    public void move(Direction direction, int m, int n) {
        int[] headPosition = snakeBody.getFirst();
        int newHeadX = headPosition[0] + direction.X;
        int newHeadY = headPosition[1] + direction.Y;

        if (newHeadX < 0) {
            newHeadX = m - 1;
        }
        if (newHeadX >= m) {
            newHeadX = 0;
        }
        if (newHeadY < 0) {
            newHeadY = n - 1;
        }
        if (newHeadY >= n) {
            newHeadY = 0;
        }

        if(snakeBodySet.contains(newHeadX + "," + newHeadY)) {
            System.out.println("Game Over");
            return;
        }

        snakeBodySet.add(newHeadX + "," + newHeadY);
        snakeBody.addFirst(new int[]{newHeadX, newHeadY});
        snakeBodySet.remove(snakeBody.getLast()[0] + "," + snakeBody.getLast()[1]);
        snakeBody.removeLast();
        System.out.println("Snake moved to: (" + direction + ")");
    }
}
