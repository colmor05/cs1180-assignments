/**
 * Implementation Lab Project 4: Catacomb Crawler
 * CS1180L - Computer Science 1 Lab
 * Wright State University - Fall 2026
 * 
 * @author Colin Brunson
 * @since 11/28/2026
 */

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

/**
 * Runs the game
 */
public class Main {
    public static void main(String[] args) throws Exception {
        
        // Creates the hero and gets the dungeon size
        Actor hero = makeActor();
        int dungeonSize = getDungeonSize();

        // Creates the monsters
        ArrayList<Actor> monsters = makeMonsters(dungeonSize);

        System.out.println("Let the adventure begin!");

        // Continues until the hero dies or escapes.
        while (hero.isAlive() && !hero.hasEscaped(dungeonSize)) {
            
            System.out.println("\n" + hero);

            // Counts monsters in adjacent rooms.
            int nearby = countNearbyMonsters(hero, monsters);

            System.out.println("You smell " + nearby + " monsters nearby.");

            // Asks hero to move
            move(hero, monsters, dungeonSize);
        }
        
        // Checks if hero survived
        if (hero.isAlive()) {
            System.out.println("You have escaped the catacomb!");
        } else {
            System.out.println("You have died! Game Over!");
        }
    }

    /**
     * Creates the hero.
     * @return the hero actor
     */
    public static Actor makeActor() {

        Scanner scnr = new Scanner(System.in);

        System.out.println("What is your name?");
        String name = scnr.nextLine();

        return new Actor(name, 100);
    }

    /**
     * Gets a valid catacomb size.
     * @return the selected size
     */
    public static int getDungeonSize() {
        
        Scanner scnr = new Scanner(System.in);

        int size = 0;

        // Repeats until the user enters a valid number
        while (size < 5 || size > 10) {
            System.out.println("How wide of a catacomb do you want to face (5-10)");

            if (scnr.hasNextInt()) {
                size = scnr.nextInt();
                scnr.nextLine();

                if (size < 5 || size > 10) {
                    System.out.println("That is not a valid size.");
                }
            } else {
                System.out.println("That is not a valid size");
                scnr.nextLine();
            }
        }
        return size;
    }

    /**
     * Creates and randomly places monsters
     * Jackson Marques de Jackson taught about ArrayList
     * @param dungeonSize size of the catacomb
     * @return list of monsters
     */
    public static ArrayList<Actor> makeMonsters(int dungeonSize) {
        
        ArrayList<Actor> monsters = new ArrayList<>();
        Random rand = new Random();

        // One monster for every 6 rooms
        int numberOfMonsters = dungeonSize * dungeonSize / 6;

        // Repeats until all monsters are created
        for (int i = 0; i < numberOfMonsters; i++) {
            boolean occupied;
            Actor monster;

            do {
                // Chooses a random room
                int row = rand.nextInt(dungeonSize);
                int col = rand.nextInt(dungeonSize);

                // Creates a monster with 25 health
                monster = new Actor("Monster " + (i + 1), 25);

                // Moves monster to a random row
                for (int r = 0; r < row; r++) {
                    monster.move("south", dungeonSize);
                }

                // Moves monster to a random column
                for (int c = 0; c < col; c++) {
                    monster.move("east", dungeonSize);
                }

                occupied = false;

                // Prevents monsters from starting in the starting and exit rooms
                if ((row == 0 && col == 0) ||
                    (row == dungeonSize - 1 &&
                    col == dungeonSize -1)) {
                    occupied = true;
                }

                // Prevents two monsters from occupying the same room
                for (Actor other : monsters) {
                    if (monster.isSameRoom(other)) {
                        occupied = true;
                    }
                }
            } while (occupied);

            // Adds a monster to the list
            monsters.add(monster);
        } 
        return monsters;
    }

    /**
     * Handles battles between the hero and monsters.
     * @param actor the hero
     * @param monsters list of monsters
     */
    public static void fight(Actor actor, ArrayList<Actor> monsters) {

        // Checks every monster in the list
        for (int i = 0; i < monsters.size(); i++) {
            
            Actor monster = monsters.get(i);

            // Starts a fight if the hero and the monster are in the same room
            if (actor.isSameRoom(monster)) {

                System.out.println("\n" + actor.toString() + " versus " + monster.toString());

                // Continues fighting while both are still alive
                while (actor.isAlive() && monster.isAlive()) {
                    actor.hit(monster);

                    // Monster attacks if it survives
                    if (monster.isAlive()) {
                        monster.hit(actor);
                    }
                }

                // Removes the monster if it is defeated
                if (!monster.isAlive()) {
                    System.out.println(monster.toString() + " has been defeated");

                    monsters.remove(i);

                    // Adjusts index after removing a monster
                    i--;
                }
            }

            // Stops fighting if hero dies
            if (!actor.isAlive()) {
                break;
            }
        }
    }


    /**
     * Counts monsters in adjacent rooms.
     * @param actor the hero
     * @param monsters list of monsters
     * @return number of nearby monsters
     */
    public static int countNearbyMonsters(Actor actor, ArrayList<Actor> monsters) {

        int count = 0;

        // Checks every monster's location
        for (Actor monster : monsters) {
            
            // Counts monsters directly next to the hero
            if (actor.inAdjacentRoom(monster)) {
                count++;
            }
        }

        return count;
    }

    /**
     * Handles the hero's movements
     * @param actor the hero
     * @param monsters list of monsters
     * @param dungeonSize size of the catacomb
     */
    public static void move(Actor actor, ArrayList<Actor> monsters, int dungeonSize) {
        
        Scanner scnr = new Scanner(System.in);

        System.out.println("Which way do you want to go? (north | south | east | west)");

        String direction = scnr.nextLine();

        // Attempts to move the hero
        if (!actor.move(direction, dungeonSize)) {
            System.out.println("You can't move that way.");
            return;
        }

        // Checks to see if the hero survived
        if (!actor.isAlive()) {
            return;
        }

        // Fights monsters in the new room.
        fight(actor, monsters);
    }
}
