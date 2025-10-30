import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Tic Tac Toe");
        System.out.println("Choose mode");
        System.out.println("1. Player vs Player \n2. Player vs NPC");
        int mode = in.nextInt();

        in.nextLine();
        System.out.println("Enter player 1 name:");
        String p1Name = in.nextLine();
        System.out.println("Enter player 1 symbol:");
        char p1Symbol = in.nextLine().charAt(0);
        Player player1 = new HumanP(p1Name, p1Symbol);

        System.out.println("Enter player 2 name:");
        String p2Name = in.nextLine();
        System.out.println("Enter player 2 symbol:");
        char p2Symbol = in.nextLine().charAt(0);
        Player player2 = (mode==1) ? new HumanP(p2Name, p2Symbol) : new NPC(p2Name, p2Symbol);
        Game game = new Game(player1, player2);
        game.start(in);
        in.close();
    }
}