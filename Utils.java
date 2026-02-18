package uno;

import uno.Card.ColoredCard.Color;

public class Utils {
    public final static String resetCode = "\u001b[0m";
    public static final String boldCode = "\u001B[1m";
    public static final String greyCode = "\u001b[38;5;231m";
    public static final String redCode = "\u001b[31m";
    public static final String greenCode = "\u001b[32m";
    public static final String purpleBgCode = "\u001b[45m";
    public static final String blackFgCode = "\u001b[30m";

    public static String getAsciiColorCode(Color color) {
        switch (color) {
            case BLUE:
                return "\u001b[44m" + blackFgCode;
            case GREEN:
                return "\u001b[42m" + blackFgCode;
            case RED:
                return "\u001b[41m" + blackFgCode;
            case YELLOW:
                return "\u001b[43m" + blackFgCode;
            default:
                return "\u000b[47m";
        }
    }

    public static void clearScreen() {
        for (int i = 0; i < 120; i++)
            System.out.println();
    }
}
