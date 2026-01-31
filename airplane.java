package ALA2;
//imports necessary classes
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.io.PrintWriter;
//Class representing an airplane with seat reservation functionality
public class airplane {
    //2D char array to represent the seat map
    private char[][] seatMap;
    //Default constructor initializing an empty seat map
    public airplane() {
        seatMap = new char [9][8];
        for (int i = 0; i < seatMap.length; i++){
            for (int j = 0; j < seatMap[i].length; j++){
                seatMap[i][j] = '.';
            }
        }
    }
    //Constructor that reads seat map from a file
public airplane(String fileName){
    seatMap = new char [9][8];
    readMap(fileName);
}
//Reads seat map from a specified file
private void readMap(String fileName){
    try{
Scanner read = new Scanner (new File (fileName));
for (int i = 0; i < seatMap.length; i++){
    for (int j = 0; j < seatMap[i].length; j++){
        seatMap[i][j] = read.next().charAt(0);
    }
}
read.close();
    }
    //If file not found, initializes an empty seat map
    catch(FileNotFoundException e){
        for (int i = 0; i < seatMap.length; i++){
            for (int j = 0; j < seatMap[i].length; j++){
                seatMap[i][j] = '.';
            }
        }
}
}
//Saves the current seat map to a specified file
public void saveMap(String filename){
    try{
        PrintWriter writer = new PrintWriter (filename); // open file for writing
        for (int i = 0; i < seatMap.length; i++){
            for (int j = 0; j < seatMap[i].length; j++){
                writer.print(seatMap[i][j] + " ");
            }
            writer.println();
        }
        writer.close();
    }
    //Displays error message if file cannot be written
    catch(FileNotFoundException e){
        System.out.println("Error writing to the file \"" + filename + "\"");
    }
}
//Validates the seat number format
private boolean checkSeatNumber(String seatNumber) throws InvalidSeatException{
    String adjusted = seatNumber.trim().toUpperCase();
    if(adjusted.matches("[1-9][A-H]")){
        return true;
    }
    else{
        throw new InvalidSeatException("Invalid seat number (row[1-9]column[A-H]). Please try again.");
    }
}
//Reserves a seat if it is available
//Returns true if reservation is successful, false otherwise
public boolean reserveSeat(String seatNumber) throws InvalidSeatException{
    checkSeatNumber(seatNumber.toUpperCase());
    int row = seatNumber.charAt(0) - '1';
    int col = seatNumber.toUpperCase().charAt(1) - 'A';
    if(seatMap[row][col] == '.'){
        seatMap[row][col] = 'X';
        System.out.println("Seat " + seatNumber.toUpperCase() + " successfully reserved.");
        return true;
    }
    else{
        System.out.println("Seat " + seatNumber + " is already reserved.");
        return false;
    }
}
//Frees a seat if it is currently reserved
//Returns true if freeing is successful, false otherwise

public boolean freeSeat(String seatNumber) throws InvalidSeatException{
    checkSeatNumber(seatNumber);
    int row = seatNumber.charAt(0) - '1';
    int col = seatNumber.toUpperCase().charAt(1) - 'A';
    if(seatMap[row][col] == 'X'){
        seatMap[row][col] = '.';
        System.out.println("Seat " + seatNumber.toUpperCase() + " successfully freed.");

        return true;
    }
    else{
        System.out.println("Seat " + seatNumber.toUpperCase() + " is already free.");
        return false;
    }
}
//Returns a string representation of the seat map

public String toString(){
    String output = "\tA\tB\tC\tD\tE\tF\tG\tH\n";
    for (int i = 0; i < seatMap.length; i++){
        output += (i + 1) + "\t";
        for (int j = 0; j < seatMap[i].length; j++){
            output += seatMap[i][j] + "\t";
        }
        output += "\n";
    }
    return output;
}

}