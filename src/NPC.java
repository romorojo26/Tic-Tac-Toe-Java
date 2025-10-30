import java.util.Random;
import java.util.Scanner;
class NPC extends Player {
    private Random rand;
    public NPC(String name, char symbol){
        super(symbol, name);
        rand = new Random();
    }
    @Override
    public void makeMove(Board board, Scanner sc){
        int row, column;
        System.out.println(name + " (" + symbol + ") is making a move...");
        while (true){
            row = rand.nextInt(3);
            column = rand.nextInt(3);
            if (board.placeMove(row, column, symbol))
                break;
        }
    }
}