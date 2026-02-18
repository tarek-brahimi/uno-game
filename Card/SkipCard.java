package uno.Card;

import uno.Game;
import uno.Utils;

public class SkipCard extends ColoredCard {

    public SkipCard(Color color) {
        super(color);
    }

    @Override
    public boolean canInsert(Card topCard) {
        return super.canInsert(topCard)
                || topCard instanceof SkipCard;
    }

    @Override
    public void print() {
        Color color = this.getColor();
        String asciiCode = Utils.getAsciiColorCode(color);
        System.out.print(asciiCode + " SKIP " + Utils.resetCode);
    }

    @Override
    public void applyAction(Game game) {
        game.skipNextPlayer();
    }
}
