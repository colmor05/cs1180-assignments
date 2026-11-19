import java.util.Scanner;

public class Lab11 {
    public static void main(String[] args) throws Exception {
        Scanner scnr = new Scanner(System.in);

        // Input for name of player 1
        System.out.println("Enter Player 1 name");
        String name1 = scnr.nextLine();

        // Input for maximum damage of player 1
        System.out.println("Enter Player 1 maximum damage");
        int damage1 = scnr.nextInt();

        // Clears the leftover newline
        // Jackson Marques de Jackson taught how to use Scanner.
        scnr.nextLine();

        // Input for name of player 2
        System.out.println("Enter Player 2 name");
        String name2 = scnr.nextLine();

        // Input for maximum damage of player 2
        System.out.println("Enter Player 2 maximum damage");
        int damage2 = scnr.nextInt();

        // Creates player 1 and 2
        Player player1 = new Player(name1, damage1);
        Player player2 = new Player(name2, damage2);

        System.out.println("BEGIN!");

        // Continues while both players have health points
        while (player1.getHealth() > 0 && player2.getHealth() > 0) {
            
            // Displays name and health
            System.out.println(player1);
            System.out.println(player2);

            // Both players attack each other
            player1.dealDamage(player2);
            player2.dealDamage(player1);

            System.out.println();
        }

        // Displays final health
        System.out.println(player1);
        System.out.println(player2);

        // Checks if both players lost
        if (player1.getHealth() <= 0 && player2.getHealth() <= 0) {
            System.out.println("Both players have been knocked out");

        // Displays player 2 wins if player 1 has no health points
        } else if (player1.getHealth() <= 0) {
            System.out.println("Winner is " + player2.getName() + ": HP " + player2.getHealth());
        
        // Displays player 1 wins if player 2 has no health points
        } else {
            System.out.println("Winner is " + player1.getName() + ": HP " + player1.getHealth());
        }

        scnr.close();
    }
}
