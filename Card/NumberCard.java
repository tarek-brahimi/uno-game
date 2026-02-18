package uno.Card;

import uno.Game;
import uno.Utils;

public class NumberCard extends ColoredCard {

    private final int number;

    public NumberCard(Color color, int number) {
        super(color);
        this.number = number;
    }

    public int getNumber() {
        return number;
    }

    @Override
    public boolean canInsert(Card topCard) {
        // If we can insert by color, just insert that way.
        if (super.canInsert(topCard)) return true;
        // Otherwise, match by number.
        if (topCard instanceof NumberCard) {
            NumberCard numberCard = (NumberCard)topCard;
            return numberCard.number == this.number;
        }

        return false;
    }

    @Override
    public void print() {
        Color color = this.getColor();
        String asciiCode = Utils.getAsciiColorCode(color);
        System.out.print(asciiCode + " " + this.getNumber() + " " + Utils.resetCode);
    }

    @Override
    public void applyAction(Game game) {

    }
}
