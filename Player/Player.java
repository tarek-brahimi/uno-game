package uno.Player;

import java.util.ArrayList;

import uno.Card.Card;
import uno.Card.ChangeColorCard;

import java.util.Scanner;
import uno.Deck;
import uno.Utils;

public class Player {
    Scanner sc = new Scanner(System.in);
    public static final int INITIAL_CARDS = 7;

    private boolean calledUno = false;
    private ArrayList<Card> cards = new ArrayList<>(INITIAL_CARDS);
    private String name;

    /// Initialize the player and pulls its `INITIAL_CARDS` cards from the deck.
    public Player(String name, Deck deck) {
        calledUno = false;
        this.name = name;

        if (name.equals("Ferhat")) {
            for (int i = 0; i < 6; i++) {
                cards.add(deck.draw());
            }
            cards.add(new ChangeColorCard());
            
        } else {            
            for (int i = 0; i < 7; i++) {
                cards.add(deck.draw());
            }
        }
    }

    /// Select a card from his deck. If no matching cards are available, try to
    /// draw a card from the deck, if that card doesn't matches, the player
    /// skips his turn.
    ///
    /// If the returned value is `null`, the player skipped his turn.
    public Card selectCard(Card top, Deck deck) {
        System.out.print("You have the following " + cards.size() +  " cards: ");
        for (int i = 0; i < cards.size(); i++) {
            cards.get(i).print();
            System.out.print(" ");
        }
        System.out.println();

        int i = 0;
        ArrayList<Card> matchingcards = new ArrayList<>(INITIAL_CARDS);

        System.out.print("--> TOP CARD IS: ");
        top.print();
        System.out.println(" <--\n");

        while (i < cards.size()) {
            if (cards.get(i).canInsert(top))
                matchingcards.add(cards.get(i));
            i++;
        }

        if (matchingcards.size() == 0) {
            Card newCard = deck.draw();

            if (newCard.canInsert(top) == true) {
                System.out.print("Player " + Utils.boldCode + name + Utils.resetCode + " draws and plays ");
                newCard.print();
                System.out.println("!");
                return newCard;
            } else {
                System.out.print("Player " + Utils.boldCode + name + Utils.resetCode + " draws ");
                newCard.print();
                System.out.println("!");
                cards.add(newCard);
                return null;
            }
        } else {
            System.out.println("--> Matching cards in your hand: \n");
            for (int k = 0; k < matchingcards.size(); k++) {
                System.out.print(Utils.greyCode + (k + 1) + ") ");
                matchingcards.get(k).print();
                System.out.println();
            }


            System.out.print("\n\nChoose a card from the above" + Utils.greyCode + " [1-" + matchingcards.size() + "]: " + Utils.resetCode);

            int selectedIdx = sc.nextInt() - 1;
            while (selectedIdx < 0 || selectedIdx >= matchingcards.size()) {
                System.out.print("Choose a card from the above" + Utils.greyCode + " [1-" + matchingcards.size() + "]: " + Utils.resetCode);
                selectedIdx = sc.nextInt();
            }

            Card selectedCard = matchingcards.get(selectedIdx);
            cards.remove(selectedCard);
            return selectedCard;
        }
    }

    public ArrayList<Card> getCards() {
        return cards;
    }

    /// Draws two cards from the deck
    public void drawTwo(Deck deck) {
        System.out.println("Player " + Utils.boldCode + name + Utils.resetCode + " draws TWO cards!");
        this.calledUno = false;
        cards.add(deck.draw());
        cards.add(deck.draw());
    }

    /// Draws four cards from the deck
    public void drawFour(Deck deck) {
        System.out.println("Player " + Utils.boldCode + name + Utils.resetCode + " draws FOUR cards!");
        this.calledUno = false;
        for (int i = 0; i < 4; i++) {
            cards.add(deck.draw());
        }
    }

    /// Whether the player doesn't have cards at all.
    public boolean hasNoCards() {
        return this.cards.isEmpty();
    }

    /// Whether the player has uno.
    public boolean hasUno() {
        return this.cards.size() == 1;
    }

    public void callUno() throws Exception {
        if (!this.hasUno())
            throw new Exception("The player cannot callout an UNO!");
        this.calledUno = true;
    }

    public boolean calledUno() {
        return this.calledUno;
    }

    public String getName() {
        return this.name;
    }

}

