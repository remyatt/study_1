class Student {
    String name;
    int age;

    // Constructor
    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Method
    public void introduce() {
        System.out.println("Hi, I'm " + name + " and I am " + age + " years old.");
    }
}

public class ClassesAndObjects {
    public static void showOOP() {
        System.out.println("\n--- Classes and Objects (Introduction) ---");

        System.out.println("1. Defining a Class and Creating an Object:");
        
        // Creating an object of the Student class
        Student s1 = new Student("Alice", 22);
        Student s2 = new Student("Bob", 20);

        System.out.print("   Object 1: ");
        s1.introduce();
        System.out.print("   Object 2: ");
        s2.introduce();

        System.out.println("\nOOP allows you to model real-world concepts as code!");
        System.out.println("\nLesson complete! Press Enter to return to menu.");
    }
}
