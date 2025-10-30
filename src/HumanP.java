import java.util.Scanner;
class HumanP extends Player {
    public HumanP(String name, char symbol){
        super(symbol, name);
    }
    @Override
    public void makeMove(Board board, Scanner sc){
        int row, column;
        while (true){
            System.out.println(name + " (" + symbol + "),  enter row (0-2): ");
            row = sc.nextInt();
            System.out.println(name + " (" + symbol + "),  enter column (0-2): ");
            column = sc.nextInt();
            if (board.placeMove(row, column, symbol))
                break;
            else
                System.out.println("Error, retry:");
        }
    }
}
