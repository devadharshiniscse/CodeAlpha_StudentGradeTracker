
import java.util.ArrayList;
import java.util.Scanner;

public class StudentGradeTracker {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Student> students = new ArrayList<>();

    static class Student {
        String id, name;
        int[] marks;

        Student(String id, String name, int[] marks) {
            this.id = id;
            this.name = name;
            this.marks = marks;
        }

        double getAverage() {
            int total = 0;
            for (int mark : marks) {
                total += mark;
            }
            return (double) total / marks.length;
        }

        String getGrade() {
            double avg = getAverage();

            if (avg >= 90) return "A";
            else if (avg >= 80) return "B";
            else if (avg >= 70) return "C";
            else if (avg >= 60) return "D";
            else return "F";
        }
    }

    static void addStudent() {
        System.out.print("Enter Student ID: ");
        String id = sc.nextLine();

        for (Student s : students) {
            if (s.id.equals(id)) {
                System.out.println("Student ID already exists!");
                return;
            }
        }

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        int[] marks = new int[3];

        for (int i = 0; i < 3; i++) {
            while (true) {
                System.out.print("Enter Subject " + (i + 1) + " Mark: ");

                try {
                    marks[i] = Integer.parseInt(sc.nextLine());

                    if (marks[i] >= 0 && marks[i] <= 100) {
                        break;
                    }

                    System.out.println("Enter marks between 0 and 100.");

                } catch (NumberFormatException e) {
                    System.out.println("Please enter a valid number.");
                }
            }
        }

        students.add(new Student(id, name, marks));
        System.out.println("Student added successfully!");
    }

    static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        for (Student s : students) {
            System.out.println("\nStudent ID: " + s.id);
            System.out.println("Name: " + s.name);
            System.out.println("Average: " + s.getAverage());
            System.out.println("Grade: " + s.getGrade());
        }
    }

    static void calculateAverage() {
        System.out.print("Enter Student ID: ");
        String id = sc.nextLine();

        for (Student s : students) {
            if (s.id.equals(id)) {
                System.out.println("Average Marks: " + s.getAverage());
                return;
            }
        }

        System.out.println("Student not found!");
    }

    static void findHighest() {
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        Student highest = students.get(0);

        for (Student s : students) {
            if (s.getAverage() > highest.getAverage()) {
                highest = s;
            }
        }

        System.out.println("Highest Average: " + highest.getAverage());
        System.out.println("Student Name: " + highest.name);
    }

    static void findLowest() {
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        Student lowest = students.get(0);

        for (Student s : students) {
            if (s.getAverage() < lowest.getAverage()) {
                lowest = s;
            }
        }

        System.out.println("Lowest Average: " + lowest.getAverage());
        System.out.println("Student Name: " + lowest.name);
    }

    static void generateReport() {
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        System.out.println("\n========== STUDENT REPORT ==========");

        for (Student s : students) {
            System.out.println("\nID: " + s.id);
            System.out.println("Name: " + s.name);

            for (int i = 0; i < s.marks.length; i++) {
                System.out.println("Subject " + (i + 1) + ": " + s.marks[i]);
            }

            System.out.println("Average: " + s.getAverage());
            System.out.println("Grade: " + s.getGrade());
        }

        System.out.println("\nTotal Students: " + students.size());
        System.out.println("====================================");
    }

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== STUDENT GRADE TRACKER =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Calculate Average");
            System.out.println("4. Find Highest Marks Average");
            System.out.println("5. Find Lowest Marks Average");
            System.out.println("6. Generate Grade Report");
            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");

            int choice;

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid choice!");
                continue;
            }

            switch (choice) {
                case 1:
                    addStudent();
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    calculateAverage();
                    break;

                case 4:
                    findHighest();
                    break;

                case 5:
                    findLowest();
                    break;

                case 6:
                    generateReport();
                    break;

                case 7:
                    System.out.println("Thank you for using Student Grade Tracker!");
                    return;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
