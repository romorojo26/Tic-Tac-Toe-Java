import java.util.Arrays;
class Board {
    private char[][] grid;
    public Board(){
        grid = new char[3][3];
        for (int row = 0; row < 3; row++){
            Arrays.fill(grid[row], ' ');
        }
    }
    public void printBoard(){
        System.out.println("    0   1   2  \n  -------------");
        for (int i = 0; i < 3; i++){
            System.out.print(i + " |");
            for (int j = 0; j <3; j++){
                System.out.print(" " + grid[i][j] + " |");
            }
            System.out.println();
            System.out.println("  -------------");
        }
    }
    public boolean placeMove(int x, int y, char symbol){
        if (x > -1 && x < 3 && y > -1 && y < 3 && grid[x][y] == ' '){
            grid[x][y] = symbol;
            return true;
        }
        return false;
    }
    public boolean checkWin(char symbol){
        for (int a = 0; a < 3; a++){
            if (grid[a][0]==symbol&&grid[a][1]==symbol&&grid[a][2]==symbol)
                return true;
            if (grid[0][a]==symbol&&grid[1][a]==symbol&&grid[2][a]==symbol)
                return true;
        }
        if (grid[0][0]==symbol&&grid[1][1]==symbol&&grid[2][2]==symbol)
            return true;
        if (grid[0][2]==symbol&&grid[1][1]==symbol&&grid[2][0]==symbol)
            return true;
        return false;
    }
    public boolean isFull(){
        for (int i = 0; i < 3; i++){
            for (int j = 0; j < 3; j++){
                if (grid[i][j]==' ')
                    return false;
            }
        }
        return true;
    }
}