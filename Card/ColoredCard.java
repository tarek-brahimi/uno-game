package uno.Card;
import uno.Game;

public abstract class ColoredCard extends Card {

    public enum Color {
        RED, BLUE, GREEN, YELLOW
    }

    private final Color color;

    public ColoredCard(Color color) {
        this.color = color;
    }

    public Color getColor() {
        return color;
    }

    @Override
    public boolean canInsert(Card topCard) {
        if (topCard instanceof ColoredCard) {
            ColoredCard topColoredCard = (ColoredCard) topCard;
            return this.color == topColoredCard.getColor();
        } else if (topCard instanceof ChangeColorCard) {
            ChangeColorCard topChangeColorCard = (ChangeColorCard) topCard;
            return this.color == topChangeColorCard.getNewColor();
        }
        return false;
    }
}

