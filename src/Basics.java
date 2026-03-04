public class Basics {
    public static void showBasics() {
        System.out.println("\n--- Java Basics ---");
        
        // Primitive Data Types
        int myInt = 10;
        double myDouble = 3.14;
        boolean myBool = true;
        char myChar = 'J';

        System.out.println("1. Primitive Types:");
        System.out.println("   int: " + myInt);
        System.out.println("   double: " + myDouble);
        System.out.println("   boolean: " + myBool);
        System.out.println("   char: " + myChar);

        // Strings
        String message = "Hello, Java Learner!";
        System.out.println("\n2. Strings (Objects in Java):");
        System.out.println("   String: " + message);
        System.out.println("   Length: " + message.length());
        System.out.println("   Uppercase: " + message.toUpperCase());

        // Arithmetic
        int sum = myInt + 5;
        System.out.println("\n3. Simple Arithmetic:");
        System.out.println("   " + myInt + " + 5 = " + sum);
        
        System.out.println("\nLesson complete! Press Enter to return to menu.");
    }
}
