/**
 * Represents a square with a given side length
 */
public class Square {
    
    // Stores the side length of the square
    private double side;

    /**
     * Creates a square with the given side length
     * @param side the length of the square's side
     * @throws NegativeLengthException if the side is negative
     */
    public Square(double side) throws NegativeLengthException {

        // Checks if the side length is negative
        if (side < 0) {
            throw new NegativeLengthException(
                "Negative length: " + side
            );
        }

        this.side = side;
    }

    /**
     * Returns a description of the square
     * @return the square's side length
     */
    public String toString() {
        return "Square with side = " + side;
    }

    /**
     * Calculates the perimeter of the square
     * @return the perimeter
     */
    public double getPerimeter() {
        return 4 * side;
    }

    /**
     * Calculates the area of the square
     * Erik Potts showed how to calculate perimeter and areas
     * @return the area
     */
    public double getArea() {
        return side * side;
    }
}
