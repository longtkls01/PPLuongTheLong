import java.util.ArrayList;
import java.util.Scanner;

class StudentManagementSystem {

    static class Student {
        String firstName;
        String lastName;

        Student(String firstName, String lastName) {
            this.firstName = firstName;
            this.lastName = lastName;
        }

        @Override
        public String toString() {
            return firstName + " " + lastName;
        }
    }

    static ArrayList<Student> students = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\nStudent Management System");
            System.out.println("1. Enter student list");
            System.out.println("2. Find students by last name");
            System.out.println("3. Find and edit students by full name");
            System.out.println("4. End");
            System.out.print("Enter your choice: ");

            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    enterStudentList();
                    break;
                case 2:
                    findStudentByLastName();
                    break;
                case 3:
                    findAndEditStudentByFullName();
                    break;
                case 4:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    // ====================== FUNCTIONS ======================

    static void enterStudentList() {
        System.out.print("Enter number of students: ");
        int n = Integer.parseInt(scanner.nextLine());

        for (int i = 0; i < n; i++) {
            System.out.print("Enter first name: ");
            String first = scanner.nextLine();
            System.out.print("Enter last name: ");
            String last = scanner.nextLine();

            students.add(new Student(first, last));
        }

        System.out.println("Students added successfully!");
    }

    static void findStudentByLastName() {
        System.out.print("Enter last name to search: ");
        String lastName = scanner.nextLine();

        boolean found = false;
        for (Student s : students) {
            if (s.lastName.equalsIgnoreCase(lastName)) {
                System.out.println("Found: " + s);
                found = true;
            }
        }

        if (!found) System.out.println("No student found with that last name.");
    }

    static void findAndEditStudentByFullName() {
        System.out.print("Enter first name: ");
        String first = scanner.nextLine();

        System.out.print("Enter last name: ");
        String last = scanner.nextLine();

        for (Student s : students) {
            if (s.firstName.equalsIgnoreCase(first) && s.lastName.equalsIgnoreCase(last)) {
                System.out.println("Found: " + s);

                System.out.print("Enter new first name: ");
                s.firstName = scanner.nextLine();

                System.out.print("Enter new last name: ");
                s.lastName = scanner.nextLine();

                System.out.println("Student updated: " + s);
                return;
            }
        }

        System.out.println("No student found with that full name.");
    }
}
