import java.util.Scanner;
public class CinemaSeating {
    public static void main( String[] args){

        Scanner input = new Scanner (System.in);

        char[][] seats = new char[4][5];
        initializeSeats(seats);
        System.out.println("KinxEmpire Cinema Seating Formation");
        displaySeats(seats);
        reserveSeat(seats,input);
        System.out.println("The Updated Seating Position: ");
        displaySeats(seats);
    }

    public static void initializeSeats(char[][] seats){
        for(int row = 0; row < seats.length; row++){
            for(int seat = 0; seat < seats[row].length; seat++){
                    seats[row][seat] = 'O';
            }
        }
    }

    public static void displaySeats(char[][] seats){
        for(int row = 0; row < seats.length; row++){
            for(int seat = 0; seat < seats[row].length; seat++){

                System.out.print(seats[row][seat] + " ");
            }
            System.out.println();
        }
    }

    public static void reserveSeat( char[][] seats, Scanner input){
        System.out.print("Enter your row Number: ");
            int row = input.nextInt();

        System.out.print("Ennter your seat Number: ");
            int seat = input.nextInt();

        seats[row - 1][seat - 1] = 'X';


    }

}
