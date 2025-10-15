package ie.atu.Week4;

import java.util.ArrayList;
import java.util.Scanner;

public class StudentApp {

    public static void main(String[] args) {

        // Create a list to store Student objects
        ArrayList<Student> students = new ArrayList<>();

        // Create a Scanner object to read input from the user
        Scanner sc = new Scanner(System.in);


        System.out.print("How many students do you want to enter? ");
        int count = sc.nextInt();
        sc.nextLine(); // Consume the newline character left by nextInt()


        for (int i = 0; i < count; i++) {
            Student student = new Student(); // Create a new Student object

            // Prompt for student's name
            System.out.print("Name: ");
            String name = sc.nextLine();
            student.setName(name);

            // Prompt for email and check if its already in use
            String email;
            boolean emailUsed;
            do {
                System.out.print("Please enter your email: ");
                email = sc.nextLine();
                emailUsed = false;

                for (Student s : students) {
                    if (s.getEmail().equalsIgnoreCase(email)) {
                        System.out.println("Sorry, email already in use. Please enter a new email.");
                        emailUsed = true;
                        break; // No need to check further if duplicate found
                    }
                }

            } while (emailUsed); // Repeat until a unique email is entered

            student.setEmail(email);

            // Prompt for course name
            System.out.print("Course: ");
            String course = sc.nextLine();
            student.setCourse(course);

            // Add the student to the list
            students.add(student);
        }

        // Display the list of students
        System.out.println("\nStudent List:");
        for (Student s : students) {
            System.out.println(s); // Assumes Student class has a toString() method
        }


        sc.close();
    }
}
