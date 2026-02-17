public class Board {

    private char[][] board;

    public Board() {
        board = new char[3][3];
        initializeBoard();
    }

    private void initializeBoard() {
        for(int i=0; i<3; i++) {
            for (int j=0; j<3; j++) {
                board[i][j] =' ';
            }
        }
    }
    

    public void displayBoard() {
    System.out.println();

    for (int i = 0; i < 3; i++) {
        System.out.print(" ");
        for (int j = 0; j < 3; j++) {
            System.out.print(board[i][j] == ' ' ? "_" : board[i][j]);
            if (j < 2) System.out.print(" | ");
        }
        System.out.println();
        if (i < 2) System.out.println("---+---+---");
    }

    System.out.println();
}



    public boolean isCellEmpty(int row, int col){
        return board[row][col] ==' ';
    }

    public void markcell(int row, int col, char symbol){
        board[row][col] = symbol;
    }

    public boolean checkWin(char symbol){

        for (int i = 0; i < 3; i++) {
            if(board[i][0] == symbol &&
               board[i][1] == symbol &&
               board[i][2] == symbol)
               return true; 
        }

        for (int j = 0; j < 3; j++){
            if(board[0][j] == symbol &&
               board[1][j] == symbol && 
               board[2][j] == symbol)
               return true;
            
            
        }

        if(board[0][0] == symbol &&
           board[1][1] == symbol &&
           board[2][2] == symbol)
           return true;
           
        if (board[0][2] == symbol &&
            board[1][1] == symbol &&
            board[2][1] == symbol)
            return true;
            
        return false;    
    }

    public void resetBoard(){
        initializeBoard();
    }


}
