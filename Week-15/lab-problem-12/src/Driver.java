import java.util.InputMismatchException;
import java.util.Scanner;

public class Driver {
    public static void main(String[] args) throws Exception {

        Scanner scnr = new Scanner(System.in);

        Square square = null;

        // Continues asking until a valid square is entered
        while (square == null) {
            System.out.println("Enter the length of the square's side");

            try {

                double side = scnr.nextDouble();

                // Creates the square
                square = new Square(side);
            } catch (InputMismatchException e) {

                System.out.println("Error: you must enter a number");

                scnr.next();
            } catch (NegativeLengthException e) {

                // Displays the custom message
                System.out.println(e.getMessage());
            }
        }

        // Prints the side, perimeter, and area of the square
        System.out.println(square);
        System.out.println("The perimeter of the square is: " + square.getPerimeter());
        System.out.println("The area of the square is: " + square.getArea());
    }
}
