package uno.Card;

import uno.Game;
import uno.Utils;

public class ReverseCard extends ColoredCard {

    public ReverseCard(Color color) {
        super(color);
    }

    @Override
    public boolean canInsert(Card topCard) {
        return super.canInsert(topCard)
                || topCard instanceof ReverseCard;
    }

    @Override
    public void print() {
        Color color = this.getColor();
        String asciiCode = Utils.getAsciiColorCode(color);
        System.out.print(asciiCode + " REVERSE " + Utils.resetCode);
    }

    @Override
    public void applyAction(Game game) {
        game.reverseDirection();
    }
}
