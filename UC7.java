

class CharacterPattern {
    private char character;
    private String[] pattern;

    // Constructor to initialize character and its 7-line pattern
    public CharacterPattern(char character, String[] pattern) {
        this.character = character;
        this.pattern = pattern;
    }

    // Getter for character
    public char getCharacter() {
        return character;
    }

    // Getter for pattern
    public String[] getPattern() {
        return pattern;
    }
}

public class UC7 {
    public static void main(String[] args) {
        // Define patterns for O, P, and S
        String[] O = {
            " ***** ",
            "*     *",
            "*     *",
            "*     *",
            "*     *",
            "*     *",
            " ***** "
        };

        String[] P = {
            "****** ",
            "*     *",
            "*     *",
            "****** ",
            "*      ",
            "*      ",
            "*      "
        };

        String[] S = {
            " ***** ",
            "*      ",
            "*      ",
            " ***** ",
            "      *",
            "      *",
            " ***** "
        };

        // Create CharacterPattern objects
        CharacterPattern oPattern = new CharacterPattern('O', O);
        CharacterPattern pPattern = new CharacterPattern('P', P);
        CharacterPattern sPattern = new CharacterPattern('S', S);

        // Store them in an array for easy access
        CharacterPattern[] word = {oPattern, oPattern, pPattern, sPattern};

        // Print banner line by line
        for (int line = 0; line < 7; line++) {
            for (CharacterPattern cp : word) {
                System.out.print(cp.getPattern()[line] + "  "); // spacing between letters
            }
            System.out.println();
        }
    }
}