import java.util.Scanner;

public class JavaStudyApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice = 0;

        System.out.println("=========#####################==");
        System.out.println("*******Welcome to the Java Study App!*******       ");
        System.out.println("=============######==================");

        while (choice != 4) {
            System.out.println("\nSelect a lesson to study:");
            System.out.println("1. Java Basics (Variables & Types)");
            System.out.println("2. Control Flow (Loops & If-statements)");
            System.out.println("3. Classes and Objects (OOP)");
            System.out.println("4. Exit from the options");
            System.out.print("\nEnter your choice: ");

            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1:
                    Basics.showBasics();
                    break;
                case 2:
                    ControlFlow.showControlFlow();
                    break;
                case 3:
                    ClassesAndObjects.showOOP();
                    break;
                case 4:
                    System.out.println("Happy Coding! Goodbye.");
                    break;
                default:
                    System.out.println("Choice not recognized. Please try again.");
            }
        }
        scanner.close();
    }
}
