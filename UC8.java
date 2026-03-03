import java.util.HashMap;
import java.util.Map;

// Represents a banner character pattern
class BannerCharacter {
    private String[] pattern;

    public BannerCharacter(String[] pattern) {
        this.pattern = pattern;
    }

    public String[] getPattern() {
        return pattern;
    }
}

public class UC8 {
    // Map to store character patterns
    private static final Map<Character, BannerCharacter> characterMap = new HashMap<>();

    // Initialize patterns
    static {
        characterMap.put('O', new BannerCharacter(new String[]{
            " *** ",
            "*   *",
            "*   *",
            "*   *",
            " *** "
        }));

        characterMap.put('P', new BannerCharacter(new String[]{
            "**** ",
            "*   *",
            "**** ",
            "*    ",
            "*    "
        }));

        characterMap.put('S', new BannerCharacter(new String[]{
            " ****",
            "*    ",
            " *** ",
            "    *",
            "**** "
        }));
    }

    // Render a word in banner style
    public static void renderWord(String word) {
        // Each banner character has 5 rows
        for (int row = 0; row < 5; row++) {
            StringBuilder line = new StringBuilder();
            for (char c : word.toCharArray()) {
                BannerCharacter bc = characterMap.get(c);
                if (bc != null) {
                    line.append(bc.getPattern()[row]).append("  "); // spacing between letters
                }
            }
            System.out.println(line);
        }
    }

    public static void main(String[] args) {
        String word = "OOPS";
        renderWord(word);
    }
}