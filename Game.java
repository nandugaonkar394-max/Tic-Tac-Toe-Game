import java.util.Scanner;

public class Game {

    private Board board;
    private Player player1;
    private Player player2;
    private Player currentPlayer;
    private Scanner sc;


    public Game() {
        board = new Board();
        player1 = new Player('X');
        player2 = new Player('O');
        currentPlayer = player1;
        sc = new Scanner(System.in);

    }

    public void startGame() {
        int moves = 0;
        boolean gameOver = false;

        while(!gameOver) {
            board.displayBoard();
            playTurn();
            moves++;

            if (board.checkWin(currentPlayer.getsymbol())) {
                board.displayBoard();
                System.out.println("Player" + currentPlayer.getsymbol() + "wins!");
                gameOver = true;
            } 
            else  if (moves == 9) {
                board.displayBoard();
                System.out.println("Game is a Draw!");
                gameOver = true;
            }
            else{
                switchPlayer();
            }   
         }
    }


    private void playTurn() {
        int position;
        int row, col;

        while (true) {
            System.out.println("Player" + currentPlayer.getsymbol() + ", enter position (1-9): ");
            position = sc.nextInt();

            if (position < 1 || position > 9){
                System.out.println("Invalid input. Try again");
                continue;


            } 

            row = (position -1)/ 3;
            col = (position- 1)% 3;

            if (board.isCellEmpty(row, col)) {
                board.markcell(row, col, currentPlayer.getsymbol());
                break;
            } 
            else{
                System.out.println("Cell already occupied. Try again.");
            }


        }
    }


    private void switchPlayer() {
        currentPlayer = (currentPlayer == player1) ? player2 : player1;
    }


    public static void main(String args[]){
        Game game = new Game();
        game.startGame();
    }
}
