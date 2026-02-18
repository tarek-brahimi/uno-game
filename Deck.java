package uno;

import java.util.Arrays;
import java.util.Collections;
// LinkedList has push and pop primitives, which are really helpful
// to implement the deck funtionality.
import java.util.LinkedList;

import uno.Card.Card;
import uno.Card.ChangeColorCard;
import uno.Card.DrawTwoCard;
import uno.Card.DrawFourCard;
import uno.Card.NumberCard;
import uno.Card.ReverseCard;
import uno.Card.ColoredCard.Color;
import uno.Card.SkipCard;

public class Deck {
  private LinkedList<Card> cards;

  public Deck() {
    this.cards = new LinkedList<>();

    // FIXME: The final number of cards after populating the deck is way off
    // the one in the PDF. We expected 108 cards, but we got *way more*

    // Populate the initial deck with a list of cards.
    // First number cards, in each color.
    for (int i = 0; i < 10; i++) {
      this.cards.add(new NumberCard(Color.BLUE, i));
      this.cards.add(new NumberCard(Color.RED, i));
      this.cards.add(new NumberCard(Color.GREEN, i));
      this.cards.add(new NumberCard(Color.YELLOW, i));
      if (i >= 1) {
        this.cards.add(new NumberCard(Color.BLUE, i));
        this.cards.add(new NumberCard(Color.RED, i));
        this.cards.add(new NumberCard(Color.GREEN, i));
        this.cards.add(new NumberCard(Color.YELLOW, i));
      }
    }

    // Action cards
    for (int i = 0; i < 2; i++) {
      this.cards.add(new SkipCard(Color.BLUE));
      this.cards.add(new SkipCard(Color.RED));
      this.cards.add(new SkipCard(Color.YELLOW));
      this.cards.add(new SkipCard(Color.GREEN));

      this.cards.add(new ReverseCard(Color.BLUE));
      this.cards.add(new ReverseCard(Color.RED));
      this.cards.add(new ReverseCard(Color.GREEN));
      this.cards.add(new ReverseCard(Color.YELLOW));

      this.cards.add(new DrawTwoCard(Color.YELLOW));
      this.cards.add(new DrawTwoCard(Color.RED));
      this.cards.add(new DrawTwoCard(Color.GREEN));
      this.cards.add(new DrawTwoCard(Color.BLUE));
    }

    this.cards.add(new ChangeColorCard());
    this.cards.add(new DrawFourCard());

    this.shuffle();
  }

  public void refill(Card[] cards) {
    this.cards.addAll(Arrays.asList(cards));
    this.shuffle();
  }

  public boolean isEmpty() {
    return this.cards.isEmpty();
  }

  public Card draw() {
    // Popping automatically handles the head changing.
    return this.cards.pop();
  }

  public void shuffle() {
    // We make use of abstraction here, since a LinkedList implements the Collection
    // interface (by being a child class of an AbstractCollection), we can use the
    // builtin collections package to our advantage.
    Collections.shuffle(this.cards);
  }
}
