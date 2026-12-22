import java.util.Scanner;

public class BinaryValuesz{
    public static void main(String[] args){

        Scanner input = new Scanner(System.in);

        while (true) {

            System.out.print("Enter an 8-bit binary String: ");
            String binary = input.nextLine();

            if (binary.length() != 8) {
                System.out.println("Please enter exactly 8 bits.");
                continue;
            }

            char[][] display = createDisplay(binary);

            printDisplay(display);

            System.out.print("Enter another 8-bit value? (yes/no): ");
            String answer = input.nextLine();

            if (!answer.equalsIgnoreCase("yes")) {
                break;
            }
        }

        input.close();
    }

   
    public static char[][] createDisplay(String binary){
        char[][] display = new char[5][4];
        for (int row = 0; row < 5; row++) {
            for (int column = 0; column < 4; column++){
                display[row][column] = ' ';
            }
        }

       
        if (binary.charAt(0) == '1') {
            display[0][0] = '#';
            display[0][1] = '#';
            display[0][2] = '#';
            display[0][3] = '#';
        }

        
        if (binary.charAt(1) == '1') {
            display[1][3] = '#';
        }

       
        if (binary.charAt(2) == '1') {
            display[3][3] = '#';
        }

       
        if (binary.charAt(3) == '1') {
            display[4][0] = '#';
            display[4][1] = '#';
            display[4][2] = '#';
            display[4][3] = '#';
        }


        if (binary.charAt(4) == '1') {
            display[3][0] = '#';
        }

       
        if (binary.charAt(5) == '1') {
            display[1][0] = '#';
        }

       
        if (binary.charAt(6) == '1') {
            display[2][0] = '#';
            display[2][1] = '#';
            display[2][2] = '#';
            display[2][3] = '#';
        }

        return display;
    }

    
    public static void printDisplay(char[][] display) {

        for (int row = 0; row < 5; row++) {

            for (int column = 0; column < 4; column++) {
                System.out.print(display[row][column]);
            }

            System.out.println();
        }
    }
}
