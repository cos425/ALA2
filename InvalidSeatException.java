package ALA2;
//Custom exception class for invalid seat numbers
public class InvalidSeatException extends Exception{
    public InvalidSeatException(){
        //Calls superclass constructor with default message
        super("Invalid Seat Number");
    }
    //Constructor that accepts a custom message
    public InvalidSeatException(String message){
        super(message);
    }
}