package uno.Card;

import uno.Game;

public abstract class Card {
    public abstract boolean canInsert(Card topCard);
    public abstract void applyAction(Game game);
    public abstract void print();
}

