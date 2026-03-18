public class UC4HelloApp{

    public static void main(String[] args) {

        // If no arguments, print default message
        if (args.length == 0) {
            System.out.println("Hello, World!");
        } else {
            // Build string of names
            StringBuilder nameBuilder = new StringBuilder();

            for (int i = 0; i < args.length; i++) {
                nameBuilder.append(args[i]);

                if (i < args.length - 1) {
                    nameBuilder.append(", ");
                }
            }

            // Print greeting
            System.out.println("Hello, " + nameBuilder.toString() + "!");
        }
    }
}