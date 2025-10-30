import java.util.Scanner;
class Game {
    private Board board;
    private Player player1;
    private Player player2;
    public Game(Player player1, Player player2){
        board = new Board();
        this.player1=player1;
        this.player2=player2;
    }
    public void start(Scanner sc){
        Player currentPlayer = player1;
        while (true){
            board.printBoard();
            currentPlayer.makeMove(board, sc);
            if (board.checkWin(currentPlayer.getSymbol())){
                board.printBoard();
                System.out.println(currentPlayer.getName() + " Congrats on winning! :D");
                break;
            }
            else if (board.isFull()){
                board.printBoard();
                System.out.println("Draw.");
                break;
            }
            currentPlayer = (currentPlayer==player1)? player2 : player1;
        }
    }
}
