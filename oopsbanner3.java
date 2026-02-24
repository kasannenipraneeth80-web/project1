public class oopsbanner3 {
    public static void main(String[] args) {
        String[] letterO = {
            " *** ",
            "*   *",
            "*   *",
            "*   *",
            " *** "
        };

        String[] letterP = {
            "**** ",
            "*   *",
            "**** ",
            "*    ",
            "*    "
        };

        String[] letterS = {
            " ****",
            "*    ",
            " *** ",
            "    *",
            "**** "
        };

        // Combine the letters line by line using String.join()
        for (int i = 0; i < letterO.length; i++) {
            String line = String.join("   ", letterO[i], letterO[i], letterP[i], letterS[i]);
            System.out.println(line);
        }
    }
}