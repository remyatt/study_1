public class ControlFlow {
    public static void showControlFlow() {
        System.out.println("\n--- Control Flow ---");

        // If-Else
        int age = 20;
        System.out.println("1. If-Else Statement:");
        if (age >= 18) {
            System.out.println("   Age " + age + " is an adult.");
        } else {
            System.out.println("   Age " + age + " is a minor.");
        }

        // For Loop
        System.out.println("\n2. For Loop (Counting to 3):");
        for (int i = 1; i <= 3; i++) {
            System.out.println("   Count: " + i);
        }

        // While Loop
        System.out.println("\n3. While Loop:");
        int count = 0;
        while (count < 2) {
            System.out.println("   Looping... " + count);
            count++;
        }

        // Switch Statement
        int day = 2;
        System.out.println("\n4. Switch Statement:");
        switch (day) {
            case 1: System.out.println("   It's Monday."); break;
            case 2: System.out.println("   It's Tuesday."); break;
            default: System.out.println("   It's another day.");
        }

        System.out.println("\nLesson complete! Press Enter to return to menu.");
    }
}
