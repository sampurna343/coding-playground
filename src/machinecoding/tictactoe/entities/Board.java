package machinecoding.tictactoe.entities;

public class Board {
    int row;
    int col;
    Sign[][] board;

    public Board(int row, int col) {
        this.row = row;
        this.col = col;
        board = new Sign[row][col];
    }

    public void assignSigns(int r, int c, Sign sign) {
        this.board[r][c] = sign;
    }

    public GameStatus getGameStatus(){
        for(int r = 0; r < 3; r++){
            if(board[r][0] == Sign.O && board[r][1] == Sign.O && board[r][2] == Sign.O){
                return GameStatus.O_WON;
            }
            if(board[r][0] == Sign.X && board[r][1] == Sign.X && board[r][2] == Sign.X){
                return GameStatus.X_WON;
            }
        }

        for(int c = 0; c < 3; c++){
            if(board[0][c] == Sign.O && board[1][c] == Sign.O && board[2][c] == Sign.O){
                return GameStatus.O_WON;
            }
            if(board[0][c] == Sign.X && board[1][c] == Sign.X && board[2][c] == Sign.X){
                return GameStatus.X_WON;
            }
        }

        if(board[0][0] == board[1][1] && board[1][1] == board[2][2]){
            if(board[0][0] == Sign.O){
                return GameStatus.O_WON;
            }
            if(board[0][0] == Sign.X){
                return GameStatus.X_WON;
            }
        }

        if(board[0][2] == board[1][1] && board[1][1] == board[2][0]){
            if(board[0][2] == Sign.O){
                return GameStatus.O_WON;
            }
            if(board[0][2] == Sign.X){
                return GameStatus.X_WON;
            }
        }

        for(int r = 0; r < 3; r++){
            for(int c = 0; c < 3; c++){
                if(board[r][c] == null){
                    return GameStatus.IN_PROGRESS;
                }
            }
        }

        return GameStatus.DRAW;
    }

    public void printBoard(){
        for(int r = 0; r < 3; r++){
            for(int c = 0; c < 3; c++){
                if(board[r][c] == null){
                    System.out.print("_");
                } else {
                    System.out.print(board[r][c]);
                }
            }
            System.out.println();
        }
    }
}
