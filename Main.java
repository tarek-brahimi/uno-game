package uno;

import uno.Player.Player;
import java.util.Scanner;

public class Main {
    static Game game;

    public static void main(String[] args) {
        Utils.clearScreen();
        printHeader();

        Scanner scan = new Scanner(System.in);

        System.out.print(Utils.boldCode + "-?-" + Utils.resetCode + " Enter the number of players" + Utils.greyCode + " [1-4] " + Utils.resetCode);
        int numberPlayers = scan.nextInt();
        while (numberPlayers < 1 || numberPlayers > 4) {
            System.err.println("\u001B[0;31mInvalid number of players!");
            System.out.print(Utils.boldCode + "-?-" + Utils.resetCode + " Enter the number of players" + Utils.greyCode + " [1-4] " + Utils.resetCode);
            numberPlayers = scan.nextInt();
        };

        int maxBots = 4 - numberPlayers;
        System.out.print(Utils.greyCode + "-?-" + Utils.resetCode + " Enter the number of bots among those players" + Utils.greyCode + " (MAX: " + maxBots + "): " + Utils.resetCode);
        int numberBots = scan.nextInt();
        while (numberBots > maxBots) {
            System.err.println("\u001B[0;31mInvalid number of bots!");
            System.out.print(Utils.greyCode + "-?-" + Utils.resetCode + " Enter the number of bots among those players" + Utils.greyCode + " (MAX: " + maxBots + "): " + Utils.resetCode);
            numberBots = scan.nextInt();
        }


        game = new Game(numberPlayers, numberBots);

        while (true) {
            boolean finished = game.playTurn();
            if (finished) {
                try {
                    Player winner = game.getWinner();
                    System.out.println("Congratulations: " + Utils.boldCode + Utils.greenCode + winner.getName() + Utils.resetCode);
                    break;
                } catch (Exception e) {
                    System.out.println("The game has no winner!");
                }
            }
        }

        scan.close();

    }

    static void printHeader() {
        
        System.out.println("\u001b[41m" + "\u001b[33m" + Utils.boldCode + "  UNO!  " + Utils.resetCode);
        System.out.println(); 
    }
}
