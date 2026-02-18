package uno.Card;

import uno.Card.ColoredCard.Color;
import uno.Game;
import uno.Utils;

public class DrawFourCard extends ChangeColorCard {

   @Override
   public void applyAction(Game game) {
       super.applyAction(game);
	   game.getNextPlayer().drawFour(game.getDeck());
   };

    @Override
    public void print() {
        if (this.getNewColor() == null)
            System.out.print(Utils.purpleBgCode + Utils.blackFgCode + " +4 " + Utils.resetCode);
        else {
            Color color = this.getNewColor();
            String asciiCode = Utils.getAsciiColorCode(color);
            System.out.print(asciiCode + " +4 " + Utils.resetCode);
        }
    }
}
