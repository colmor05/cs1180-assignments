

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
        
        Actor hero = makeActor();
        int dungeonSize = getDungeonSize();

        ArrayList<Actor> monsters = makeMonsters(dungeonSize);

        System.out.println("Let the adventure begin!");

        // Continues until the hero dies or escapes.
        while (hero.isAlive() && !hero.hasEscaped(dungeonSize)) {
            
            System.out.println("\n" + hero);

            int nearby = countNearbyMonsters(hero, monsters);

            System.out.println("You smell " + nearby + " monsters nearby.");

            move(hero, monsters, dungeonSize);
        }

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

        for (int i = 0; i < numberOfMonsters; i++) {
            boolean occupied;
            Actor monster;

            do {
                int row = rand.nextInt(dungeonSize);
                int col = rand.nextInt(dungeonSize);

                // Creates a monster at the starting corner.
                monster = new Actor("Monster " + (i + 1), 25);

                for (int r = 0; r < row; r++) {
                    monster.move("south", dungeonSize);
                }

                for (int c = 0; c < col; c++) {
                    monster.move("east", dungeonSize);
                }

                occupied = false;

                // Checks the starting and exit rooms.
                if ((row == 0 && col == 0) ||
                    (row == dungeonSize - 1 &&
                    col == dungeonSize -1)) {
                    occupied = true;
                }

                for (Actor other : monsters) {
                    if (monster.isSameRoom(other)) {
                        occupied = true;
                    }
                }
            } while (occupied);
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

        for (int i = 0; i < monsters.size(); i++) {
            
            Actor monster = monsters.get(i);

            if (actor.isSameRoom(monster)) {

                System.out.println("\n" + actor.toString() + " versus " + monster.toString());
                while (actor.isAlive() && monster.isAlive()) {
                    actor.hit(monster);

                    if (monster.isAlive()) {
                        monster.hit(actor);
                    }
                }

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

        for (Actor monster : monsters) {

            if (actor.inAdjacentRoom(monster)) {
                count++;
            }
        }

        return count;
    }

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
