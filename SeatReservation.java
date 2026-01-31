package ALA2;
//Imports necessary classes
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
//Main class for seat reservation
public class SeatReservation {
    public static void main(String[] args) {
//Creates an airplane object and loads seat map from file
        airplane myAirplane = new airplane("seatmap.txt");
        //Displays the current seat map
        System.out.println(myAirplane.toString());
    //Sets up scanner for user input
    Scanner keyboard = new Scanner(System.in);
    int operation = 0;
    do{
        //Displays menu options
        System.out.println("1. Reserve a seat");
        System.out.println("2. Cancel a reservation");
        System.out.println("3. Quit");
        System.out.print("Enter operation number: ");
        //Gets user input for operation
        operation = keyboard.nextInt();
        keyboard.nextLine();
        System.out.println();
        try{
            //Performs operation based on user input
        if(operation == 1){
            System.out.println("Enter seat Number : ");
            String seatNumber = keyboard.nextLine();
            //Reserves the specified seat
            myAirplane.reserveSeat(seatNumber);
        }
        else if(operation == 2){
            System.out.println("Enter seat Number : ");
            String seatNumber = keyboard.nextLine();
            //Frees the specified seat
            myAirplane.freeSeat(seatNumber);
        }
        if(operation != 3){
            //Displays the updated seat map
            System.out.println(myAirplane.toString());
        }
    }
    //Catches invalid seat exceptions
    catch(InvalidSeatException e){
        System.out.println(e.getMessage());
    }
}
    while(operation != 3);
    //Exits the program and saves the seat map to file
System.out.println("Thank you for using my airplane seat reservation program");
myAirplane.saveMap("seatmap.txt");
keyboard.close();

}
}