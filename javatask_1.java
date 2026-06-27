import java.util.ArrayList;
import java.util.Scanner;

public class GradeTracker {

    // A simple inner class to keep student data organized
    static class Student {
        String name;
        double grade;

        public Student(String name, double grade) {
            this.name = name;
            this.grade = grade;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Student> studentList = new ArrayList<>();

        System.out.println("=========================================");
        System.out.println("     WELCOME TO STUDENT GRADE TRACKER    ");
        System.out.println("=========================================");

        // --- Data Input Loop ---
        while (true) {
            System.out.print("\nEnter student name (or type 'done' to finish): ");
            String name = scanner.nextLine().trim();

            if (name.equalsIgnoreCase("done")) {
                break;
            }

            if (name.isEmpty()) {
                System.out.println("Name cannot be empty. Please try again.");
                continue;
            }

            double grade = -1;
            while (true) {
                System.out.print("Enter grade for " + name + " (0 - 100): ");
                try {
                    grade = Double.parseDouble(scanner.nextLine());
                    if (grade >= 0 && grade <= 100) {
                        break; // Valid grade, exit loop
                    } else {
                        System.out.println("Invalid input. Grade must be between 0 and 100.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input. Please enter a valid numerical grade.");
                }
            }

            // Store data in the ArrayList
            studentList.add(new Student(name, grade));
        }

        // --- Calculations & Summary Report ---
        if (studentList.isEmpty()) {
            System.out.println("\nNo student data was entered. Exiting program.");
        } else {
            double total = 0;
            double highest = studentList.get(0).grade;
            double lowest = studentList.get(0).grade;
            
            String highestStudent = studentList.get(0).name;
            String lowestStudent = studentList.get(0).name;

            System.out.println("\n=========================================");
            System.out.println("             SUMMARY REPORT              ");
            System.out.println("=========================================");
            System.out.printf("%-20s | %-10s\n", "Student Name", "Grade");
            System.out.println("-----------------------------------------");

            for (Student student : studentList) {
                // Display individual records
                System.out.printf("%-20s | %-10.2f\n", student.name, student.grade);
                
                // Track total for average
                total += student.grade;

                // Track highest score
                if (student.grade > highest) {
                    highest = student.grade;
                    highestStudent = student.name;
                }

                // Track lowest score
                if (student.grade < lowest) {
                    lowest = student.grade;
                    lowestStudent = student.name;
                }
            }

            double average = total / studentList.size();

            // --- Performance Analytics ---
            System.out.println("-----------------------------------------");
            System.out.printf("Total Students : %d\n", studentList.size());
            System.out.printf("Average Score  : %.2f\n", average);
            System.out.printf("Highest Score  : %.2f (%s)\n", highest, highestStudent);
            System.out.printf("Lowest Score   : %.2f (%s)\n", lowest, lowestStudent);
            System.out.println("=========================================");
        }

        scanner.close();
    }
}