package uno.Card;

import uno.Game;
import uno.Utils;

public class DrawTwoCard extends ColoredCard {
    public DrawTwoCard(Color color) {
        super(color);
    }

    @Override
    public void print() {
        Color color = this.getColor();
        String asciiCode = Utils.getAsciiColorCode(color);
        System.out.print(asciiCode + " DRAW TWO " + Utils.resetCode);
    }

    @Override
    public void applyAction(Game game) {
      game.getNextPlayer().drawTwo(game.getDeck());
    };
}
