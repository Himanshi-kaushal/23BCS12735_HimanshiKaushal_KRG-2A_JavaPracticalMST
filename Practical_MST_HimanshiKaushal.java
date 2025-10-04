/*Question 1: Java Collection Framework
Write a Java program that uses an ArrayList to store a list of student names. Implement a method to add a name, remove a name, and display all names in alphabetical order. Handle the case where the list is empty using a custom exception.
Expected Output Example:
Adding names: Alice, Bob, Charlie
Sorted names: Alice, Bob, Charlie
Removing Bob...
Sorted names after removal: Alice, Charlie
Attempting to display empty list...
Error: Student list is empty! */

/*Question 3: Exception Handling
Write a Java program that reads a list of integers from the user into an ArrayList. Calculate the average of the numbers. Handle the following exceptions:
1. ArithmeticException if the list is empty (to avoid division by zero).
2. Use a try-catch block to manage these exceptions and provide meaningful error messages.
Expected Output Example:
Enter numbers (type 'done' to finish):
45
23
abc
Error: Invalid input, please enter a valid integer.
67
done
Average: 45.0 */

import java.util.*;

class EmptyStudentListException extends Exception {
    public EmptyStudentListException(String message) {
        super(message);
    }
}

public class MenuDrivenProgram {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<String> studentList = new ArrayList<>();
    static ArrayList<Integer> numbersList = new ArrayList<>();

    public static void addStudent() {
        System.out.print("Enter student name to add: ");
        String name = sc.next();
        studentList.add(name);
        System.out.println(name + " added successfully!");
    }

    public static void removeStudent() {
        System.out.print("Enter student name to remove: ");
        String name = sc.next();
        if (studentList.remove(name)) {
            System.out.println(name + " removed successfully!");
        } else {
            System.out.println("Name not found in the list.");
        }
    }

    public static void displayStudents() {
        try {
            if (studentList.isEmpty()) {
                throw new EmptyStudentListException("Student list is empty!");
            }
            Collections.sort(studentList);
            System.out.println("Sorted names: " + studentList);
        } catch (EmptyStudentListException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void readNumbers() {
        numbersList.clear();
        System.out.println("Enter numbers (type 'done' to finish): ");
        while (true) {
            String input = sc.next();
            if (input.equalsIgnoreCase("done")) break;
            try {
                int num = Integer.parseInt(input);
                numbersList.add(num);
            } catch (NumberFormatException e) {
                System.out.println("Error: Invalid input, please enter a valid integer.");
            }
        }
    }

    public static void calculateAverage() {
        try {
            if (numbersList.isEmpty()) {
                throw new ArithmeticException("Cannot calculate average of empty list.");
            }
            int sum = 0;
            for (int num : numbersList) sum += num;
            double avg = (double) sum / numbersList.size();
            System.out.println("Average: " + avg);
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n=== Menu ===");
            System.out.println("1. Add Student (Q1)");
            System.out.println("2. Remove Student (Q1)");
            System.out.println("3. Display Students (Q1)");
            System.out.println("4. Enter Numbers (Q3)");
            System.out.println("5. Calculate Average (Q3)");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1: addStudent(); break;
                case 2: removeStudent(); break;
                case 3: displayStudents(); break;
                case 4: readNumbers(); break;
                case 5: calculateAverage(); break;
                case 0: System.out.println("Exiting..."); break;
                default: System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 0);
    }
}
