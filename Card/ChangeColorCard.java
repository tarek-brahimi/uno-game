package uno.Card;

import uno.Game;
import uno.Utils;
import uno.Card.ColoredCard.Color;

public class ChangeColorCard extends Card {

    private ColoredCard.Color newColor;

    public ColoredCard.Color getNewColor() {
        return newColor;
    }

    @Override
    public boolean canInsert(Card topCard) { 
        if (topCard instanceof ChangeColorCard) {
            ChangeColorCard prevCard = (ChangeColorCard) topCard;
            return prevCard.getNewColor() != null && this.newColor != null
                    && prevCard.getNewColor() == this.newColor;
        }
        return true;
    }

    @Override
    public void print() {
        if (newColor == null)
            System.out.print("\u001b[45m\u001b[30m" + " CHANGE COLOR " + Utils.resetCode);
        else {
            Color color = this.getNewColor();
            String asciiCode = Utils.getAsciiColorCode(color);
            System.out.print(asciiCode + " CHANGE COLOR " + Utils.resetCode);

        }
    }

    @Override
    public void applyActio(Game game) {
        
        while (true) {
            try {
                System.out.print(Utils.boldCode + "-?- " + Utils.resetCode);
                System.out.print("Enter the color to apply ");
                System.out.print(Utils.greyCode + "[RED, GREEN, BLUE, YELLOW] " + Utils.resetCode);
                String name = game.scanner().nextLine();
                newColor = Color.valueOf(name);
                break;
            } catch (Exception e) {
                System.err.println(Utils.redCode + "Invalid color!" + Utils.resetCode);
            }
        }

    }
}






















