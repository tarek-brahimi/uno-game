package uno.Player;

import java.util.ArrayList;
import java.lang.Thread;

import uno.Card.Card;
import uno.Deck;
import uno.Utils;

public class Bot extends Player {
    public Bot(int number, Deck deck) {
        super("Bot #" + number, deck);
    }

    @Override
    public Card selectCard(Card top, Deck deck) {
        int i = 0 ;

        System.out.print(Utils.greyCode +  "Bot is thinking ");
        for (int k = 0; k < 5; k++) {
            System.out.print(".");
            try { Thread.sleep(500); } catch (Exception e) { /* Ignore... */}
        }
        System.out.println(Utils.resetCode);

        ArrayList<Card> cards = super.getCards();
        ArrayList<Card> matchingcards = new ArrayList<>(INITIAL_CARDS);
        while (i < cards.size()) {
            if (cards.get(i).canInsert(top) == true)
                matchingcards.add(cards.get(i));
            i++;
        }

        if (matchingcards.size() == 0) {
            Card newCard = deck.draw();
            cards.add(newCard) ;
            if (newCard.canInsert(top) == true) {
                System.out.print("The bot selected: ");
                newCard.print();
                return newCard;
            } else {
                return null;
            }
        } else {
            Card selectedCard = matchingcards.get(0);

            System.out.print("The bot selected: ");
            selectedCard.print();
            System.out.println();

            cards.remove(selectedCard);
            return selectedCard;
        }

    }
}