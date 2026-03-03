public class UC_6 {

    // Helper method for 'O'
    public static String[] buildO() {
        return new String[]{
            " *** ",
            "*   *",
            "*   *",
            "*   *",
            " *** "
        };
    }

    // Helper method for 'P'
    public static String[] buildP() {
        return new String[]{
            "**** ",
            "*   *",
            "**** ",
            "*    ",
            "*    "
        };
    }

    // Helper method for 'S'
    public static String[] buildS() {
        return new String[]{
            " ****",
            "*    ",
            " *** ",
            "    *",
            "**** "
        };
    }

    public static void main(String[] args) {
        // Banner word: OOPS
        String[][] banner = { buildO(), buildO(), buildP(), buildS() };

        // Print banner line by line
        for (int row = 0; row < banner[0].length; row++) {
            for (int col = 0; col < banner.length; col++) {
                System.out.print(banner[col][row] + "   "); // spacing between letters
            }
            System.out.println();
        }
    }
}