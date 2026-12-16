import java.util.Scanner;

public class AirlineReservation{
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        String[] flightNumbers = {"SC101", "SC202", "SC303"};
        String[] destinations = {"Abuja", "Port Harcourt", "Enugu"};
        char[][][] flightSeats = new char[3][][];

        flightSeats[0] = new char[4][4];
        flightSeats[1] = new char[5][4];
        flightSeats[2] = new char[6][4];

        initializeSeats(flightSeats);

        System.out.println(">>>>>>>>>>>>>>>>>>>>>>>>");
        System.out.println("  Airline Reservation  ");
        System.out.println("<<<<<<<<<<<<<<<<<<<<<<<<");

        System.out.println("Flights from Lagos: ");
        displayDestinations(flightNumbers, destinations);

        int selectedFlight = selectDestination(input, destinations.length);
        System.out.println("Flight: " + flightNumbers[selectedFlight] + "Destination: " + destinations[selectedFlight]);

        displaySeats(flightSeats[selectedFlight]);
        reserveSeat(flightSeats[selectedFlight], input);

        System.out.println("The Updated seating Position: ");
        displaySeats(flightSeats[selectedFlight]);
    }

    public static void initializeSeats(char[][][] flightSeats){
        for(int flight = 0; flight < flightSeats.length; flight++){
        for(int row = 0; row < flightSeats[flight].length; row++){
        for(int seat = 0; seat < flightSeats[flight][row].length; seat++){
            flightSeats[flight][row][seat] = 'O';
        }
        }
        }
    }

    public static void displayDestinations(String[] flightNumbers, String[] destinations){
        for (int index = 0; index < flightNumbers.length; index++){
            System.out.println((index + 1) + ". " + destinations[index] + " " + flightNumbers[index]);

        }
    }

    public static int selectDestination(Scanner input, int numberOfFlights) {
        System.out.print("\nChoose your destination: ");
        int choice = input.nextInt();
        while (choice < 1 || choice > numberOfFlights){
            System.out.println("Invalid destination selection.");
            System.out.print("Choose your destination: ");
            choice = input.nextInt();

        }
        return choice - 1;
    }

    public static void displaySeats(char[][] seats) {
        System.out.print("      ");
        for (int seat = 0; seat < seats[0].length; seat++){
            System.out.print((seat + 1) + " ");

        }
        System.out.println();

        for (int row = 0; row < seats.length; row++){
            System.out.print("Row " + (row + 1) + " ");
            for (int seat = 0; seat < seats[row].length; seat++){
                System.out.print(seats[row][seat] + " ");

            }
            System.out.println();
        }
    }

    public static void reserveSeat(char[][] seats, Scanner input){
        System.out.println("Enter row number: ");
        int row = input.nextInt();
        while (row < 1 || row > seats.length) {

            System.out.println("Invalid row number.");
            System.out.print("Enter row number: ");
            row = input.nextInt();

        }

        System.out.print("Enter seat number: ");
        int seat = input.nextInt();
        while (seat < 1 || seat > seats[row - 1].length) {
            System.out.println("Invalid seat number.");
            System.out.print("Enter seat number: ");
            seat = input.nextInt();

        }
        seats[row - 1][seat - 1] = 'X';
        System.out.println("Seat reserved successfully!");
    }

}

