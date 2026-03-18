public class UC5HelloApp {
    public static void main(String[] args) {

        // Check if no arguments are passed
        if (args.length == 0) {
            System.out.println("Hello, World!");
            return;
        }

        // Use StringBuilder to build output
        StringBuilder nameBuilder = new StringBuilder("Hello, ");
        boolean first = true;

        // Enhanced for loop
        for (String name : args) {
            if (!first) {
                nameBuilder.append(", ");
            }
            nameBuilder.append(name);
            first = false;
        }

        nameBuilder.append("!");
        System.out.println(nameBuilder.toString());
    }
}