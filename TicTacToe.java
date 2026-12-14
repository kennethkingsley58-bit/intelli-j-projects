import java.util.Scanner;
public class TicTacToe{
    public static void displayBoard(char[][] board){

System.out.println(board[0][0] + " | " + board[0][1] + " | " + board[0][2]);
System.out.println("---+---+---");
System.out.println(board[1][0] + " | " + board[1][1] + " | " + board[1][2]);
System.out.println("---+---+---");
System.out.println(board[2][0] + " | " + board[2][1] + " | " + board[2][2]);
}

public static void main(String[] args){
Scanner input = new Scanner(System.in);

char[][] board = {
                {'1', '2', '3'},
                {'4', '5', '6'},
                {'7', '8', '9'}
                 };
char player = 'X';
        for (int next = 1; next <= 9; next++){
            System.out.println();
            System.out.print("Player " + player + ", select your position (1-9): ");
            int position = input.nextInt();

            int row = (position - 1) / 3;
            int column = (position - 1) % 3;    
        
    
            if (board[row][column] == (char)('0' + position)){
             board[row][column] = player;
}
            
            

            System.out.println();

            displayBoard(board);

            if (player == 'X'){
                player = 'O';
            } else {
                player = 'X';
            }
                System.out.println();
        }

        input.close();
    }
}

