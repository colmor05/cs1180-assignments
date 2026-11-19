import java.util.Random;

public class Player {
    private String name;
    private int health;
    private int maxDamage;

    private static Random random = new Random();

    /**
     * Creates new player
     * @param name the player's name
     * @param maxDamage the maximum damage the player can deal
     */
    public Player(String name, int maxDamage) {
        
        // Sets name, health, and maxDamage
        // This keyword learned from GeeksforGeeks (https://www.geeksforgeeks.org/java/java-this-keyword/)
        this.name = name;
        this.health = 100;
        this.maxDamage = maxDamage;
    }

    /**
     * Changes player's name
     * @param name new player name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the player's name
     * @return the player's name
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the player's current health
     * @return the player's health
     */
    public int getHealth() {
        return health;
    }

    /**
     * Gets the player's max damage 
     * @return the max damage
     */
    public int getMaxDamage() {
        return maxDamage;
    }


    /**
     * Deals random damage to the player based on the other player's max damage
     * @param other the attacking player
     */
    public void dealDamage(Player other) {

        // Generates damage between 0 and other player's max damage
        int damage = random.nextInt(other.maxDamage + 1);

        // Subtracts the damage from this player's health
        health -= damage;
    }

    /**
     * Displays the player's name and current health
     * @return the player's name and health points
     */
    @Override
    public String toString() {
        return name + ": HP " + health;
    }
}
