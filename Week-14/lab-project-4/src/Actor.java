import java.util.Random;

/**
 * Represents a charactor or monster inside the catacomb.
 * Actor has health, damage, and a location in the dungeon.
 */
public class Actor {
    
    // Stores the actor's information
    private String name;
    private int health;
    private int maxDamage = 5;
    private int row;
    private int col;

    /**
     * Creates an empty actor.
     */
    public Actor() {
        this("", 0);
    }

    /**
     * Creates an actor with a name, and health.
     * @param charName the actor's name
     * @param health the actor's starting health
     */
    public Actor(String charName, int health) {
        this.name = charName;
        this.health = health;
        
        // Hero can deal up to 10 damage
        if (health == 100) {
            maxDamage = 10;
        }
        
        this.row = 0;
        this.col = 0;
    }

    /**
     * Checks if the actor is alive.
     * @return true if health is greater than 0
     */
    public boolean isAlive() {
        return health > 0;
    }

    /**
     * Checks if the actor reached the exit.
     * @param dungeonSize the size of the dungeon
     * @return true if the actor is in the southeast corner
     */
    public boolean hasEscaped(int dungeonSize) {
        return row == dungeonSize - 1 && col == dungeonSize - 1;
    }

    /**
     * Checks wjetjer another actor is in an adjacent room
     * @param other the other actor
     * @return true if both actors share a location
     */
    public boolean isSameRoom(Actor other) {
        return row == other.row && col == other.col;
    }

    /**
     * Checks whether another actor is in an adjacent room.
     * @param other the other actor
     * @return true if the other actor is in any direction
     */
    public boolean inAdjacentRoom(Actor other) {
        int rowDifference = Math.abs(row - other.row);
        int colDifference = Math.abs(col - other.col);

        return rowDifference + colDifference == 1;
    }

    /**
     * Attacks another actor
     * @param other the actor being attacked
     */
    public void hit(Actor other) {
        // GeeksForGeeks showed how to generage random numbers (https://www.geeksforgeeks.org/java/generating-random-numbers-in-java/)
        Random rand = new Random();
        int damage = rand.nextInt(maxDamage);

        other.health -= damage;

        System.out.println(name + " hits " + other.name + " for " + damage);
    }

    /**
     * Moves the actor in the selected direction.
     * @param direction the direction to move
     * @param dungeonSize the size of the dungeon
     * @return true if the move was successful
     */
    public boolean move(String direction, int dungeonSize) {

        int newRow = row;
        int newCol = col;

        if (direction.equalsIgnoreCase("north")) {
            newRow--;
        } else if (direction.equalsIgnoreCase("south")) {
            newRow++;
        } else if (direction.equalsIgnoreCase("east")) {
            newCol++;
        } else if (direction.equalsIgnoreCase("west")) {
            newCol--;
        } else {
            return false;
        }

        // Checks the catacomb boundaries
        if (newRow < 0 || newRow >= dungeonSize ||
            newCol < 0 || newCol >= dungeonSize) {
            return false;
        }

        row = newRow;
        col = newCol;

        // Only the hero loses health when moving
        if (maxDamage == 10) {
            health -= 2;
        }

        return true;
    }

    /**    
     * Displays the actor's information
     * 
     * @return actor's name, location, and health
     */
    @Override
    public String toString() {
        return name + " at " + row + ", " + col +
            " with " + health + " health";
    }
}
