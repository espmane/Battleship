package Battleship;

import java.util.Scanner;

public class BattleshipGame {
    public static void main(String[] args) {
        final int OCEAN_SIZE = 7;
        final int SHIP_LENGTH = 3;

        int[] ocean = new int[OCEAN_SIZE];
        boolean[] hits = new boolean[OCEAN_SIZE];

        // start position
        // fill ship pos with 1's
        int start = 1;
        for (int i = start; i < start + SHIP_LENGTH; i++) {
            ocean[i] = 1;
        }

        Scanner scanner = new Scanner(System.in);
        int hitCount = 0;
        int shotsFired = 0;

        System.out.println("=== Welcome, Captain! ===");
        System.out.println("Enemy ship is hiding on positions 0-6.");
        System.out.println("Sink it by hitting all 3 cells");


        while (hitCount < SHIP_LENGTH) {
            System.out.print("Enter your shot (0-6): ");
            int guess;
            guess = Integer.parseInt(scanner.nextLine());

            // check if was hit already
            if (hits[guess]) {
                System.out.println("You already fired at this location.");
                continue;
            }

            hits[guess] = true;

            // hit register
            if (ocean[guess] == 1) {
                System.out.println("Hit!");
                hitCount++;
                shotsFired++;
            } else {
                System.out.println("Miss!");
                shotsFired++;
            }
        }

        System.out.println("You sank my battleship!");
        System.out.println("Victory! You sank the enemy ship in " + shotsFired + " shots!");
        scanner.close();
    }
}
