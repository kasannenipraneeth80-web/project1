public class HelloAppUC6 {
    public static void main(String[] args) {
        // Check if no arguments are provided
        if (args.length == 0) {
            System.out.println("Hello, World!");
        } else {
            StringBuilder nameBuilder = new StringBuilder();

            // Enhanced for loop to iterate through arguments
            for (String name : args) {
                nameBuilder.append(name).append(", ");
            }

            // Defensive check before substring
            if (nameBuilder.length() > 0) {
                // Remove the trailing ", "
                String names = nameBuilder.substring(0, nameBuilder.length() - 2);
                System.out.println("Hello, " + names + "!");
            }
        }
    }
}