package machinecoding.tictactoe.entities;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class Game {
    Queue<Player> players;
    Board board;

    public Game() {
        this.players = new LinkedList<>();
        this.players.add(new Player(Sign.X));
        this.players.add(new Player(Sign.O));
        this.board = new Board(3, 3);
    }

    public void start(){
        Scanner in = new Scanner(System.in);
        while(!players.isEmpty()){
            Player player = players.poll();
            board.printBoard();
            System.out.println(player.playerSign + "'s turn. put input in row,col format");

            //>>>Take Input
            String input = in.nextLine();
            String[] coordinates = input.split(",");
            int row = Integer.parseInt(coordinates[0]);
            int col = Integer.parseInt(coordinates[1]);
            //<<<

            board.assignSigns(row, col, player.playerSign);

            GameStatus status = board.getGameStatus();

            if(status == GameStatus.IN_PROGRESS){
                players.add(player);
            } else if(status == GameStatus.X_WON){
                System.out.println(player.playerSign + " Won");
                break;
            } else if(status == GameStatus.O_WON){
                System.out.println(player.playerSign + " Won");
                break;
            } else {
                System.out.println(GameStatus.DRAW.name());
                break;
            }

        }
    }
}
