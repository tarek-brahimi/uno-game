package uno;

import java.util.Scanner;

import uno.Card.Card;
import uno.Player.Bot;
import uno.Player.Player;

import java.util.LinkedList;

public class Game {
    private Player[] players;
    private int currentPlayerIdx;
    private int winnerPlayerIdx;

    // The deck, from which the players will draw cards from if needed.
    private Deck deck;

    // The discard pile, where cards are being placed. The top of this pile
    // will be used to check if a card can be placed.
    private LinkedList<Card> discardPile;

    /// The current direction of play, affected by ReverseCards
    private enum Direction {
        LEFT, RIGHT
    };

    private Direction direction = Direction.LEFT;

    // Keep a scanner around for resource efficiency. Automatically cleaned up
    // with the implicit destructor of the clas.
    private Scanner scan;

    public Game(int numPlayers, int numberBots) {
        // Deck has to be initialized first
        this.deck = new Deck();
        this.discardPile = new LinkedList<>();
        this.discardPile.push(this.deck.draw());
        // Also initialize the scanner used to prompt.
        this.scan = new Scanner(System.in);
        // No winner for now.
        this.winnerPlayerIdx = -1;

        this.players = new Player[numPlayers + numberBots];
        for (int i = 0; i < numPlayers; i++) {
            System.out.print(Utils.boldCode + "-?- " + Utils.resetCode + "Player " + (i+1) + ", enter your name: ");
            String name = scan.nextLine();            
            this.players[i] = new Player(name, this.deck);
        }
        for (int i = numPlayers; i < numPlayers + numberBots; i++) {
            this.players[i] = new Bot(i - numPlayers, this.deck);
        }
    }

    public Deck getDeck() {
        return this.deck;
    }

    public Player getCurrentPlayer() {
        return this.players[this.currentPlayerIdx];
    }

    public Player getWinner() throws Exception {
        if (this.winnerPlayerIdx == -1)
            throw new Exception("There is currently no winner!");
        return this.players[this.winnerPlayerIdx];
    }

    private int getNextPlayerIdx() {
        if (this.direction == Direction.LEFT) {
            if (this.currentPlayerIdx == 0)
                return this.players.length - 1;
            else
                return this.currentPlayerIdx - 1;
        } else {
            return (this.currentPlayerIdx + 1) % this.players.length;
        }
    }
   
    public void skipNextPlayer() {
        this.currentPlayerIdx = this.getNextPlayerIdx();
    }

    public Player getNextPlayer() {
        // Special case: We need to wrap around, so we use the modulo
        // operator to our advantage.
        return this.players[this.getNextPlayerIdx()];
    }

    public void reverseDirection() {
        if (this.direction == Direction.LEFT)
            this.direction = Direction.RIGHT;
        else
            this.direction = Direction.LEFT;
    }
  
    public boolean playTurn() {
        Utils.clearScreen();
        Player currentPlayer = this.getCurrentPlayer();
        System.out.println("Player " + Utils.boldCode + currentPlayer.getName() + Utils.resetCode + ", it's your turn to play!");
        System.out.println("---------------------------------------------------\n");

        // First, always play a card.
        Card selectedCard = currentPlayer.selectCard(this.discardPile.peek(), this.deck);
        if (selectedCard != null) {
            selectedCard.applyAction(this);
            this.discardPile.push(selectedCard);
        } else {
            // There is no matching card.
            // Select the next player for the next playTurn call.
            System.out.println("You have no matching cards!");
        }

        // If the player has no cards, he's the winner
        if (currentPlayer.hasNoCards()) {
            this.winnerPlayerIdx = this.currentPlayerIdx;
            return true;
        }

        // If the player is a bot, he will never call/denounce a uno.
        // Yes this makes bots quite easy to play against, we could for example make a random number generator,
        // deciding whether the bot will denounce whoever, but its too complicated and out of scope.
        if (!(currentPlayer instanceof Bot)) {
            // Second, ask the player if he wants to call that he has an uno.
            System.out.print(Utils.boldCode + "-?- " + Utils.resetCode + "Call UNO? ");
            boolean callUno = this.scan.nextBoolean();
            if (callUno) {
                try {
                    currentPlayer.callUno();
                } catch (Exception e) {
                    System.out.println("\u001B[1;31m" + e.getMessage() + "\u001B[0m");
                }
            }

            // Finally ask him if he wants to denounce an uno from.
            System.out.print("\u001B[1m-?-\u001B[22m Do you want to denounce a player that didn't call an UNO? ");
            boolean denounceUno = this.scan.nextBoolean();
            if (denounceUno) {
                System.out.print("--? Enter the player number you want to denounce [1-" + players.length+"] :");
                int denouncedPlayerIdx = this.scan.nextInt() - 1;
                if (denouncedPlayerIdx < 0 || denouncedPlayerIdx > this.players.length) {
                    System.out.println("\u001B[1;31m" + "Invalid player number!" + "\u001B[0m");
                } else {
                    // Denounce the player.
                    Player toDenounce = players[denouncedPlayerIdx];
                    if (toDenounce.hasUno() && !toDenounce.calledUno()) {
                    // The player had an uno and didnt call it out!
                    toDenounce.drawTwo(deck); 
                    } else {
                        System.out.println("\u001B[1;31m" + "This player didn't have a UNO!" + "\u001B[0m");
                    }
                }
            }
        }

        // Finally, select the next player.
        System.out.print("Press enter to continue.");
        scan.nextLine(); // wait for user to press enter.
        this.currentPlayerIdx = this.getNextPlayerIdx();
        return false;
    }

    public Scanner scanner() {
        return this.scan;
    }
}
