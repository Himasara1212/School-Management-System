package Service;

import java.util.ArrayList;
import java.util.Scanner;

public class StudentService {
    static ArrayList<StudentService> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public StudentService(String id, String name, int age, String address, String contact, int grade) {
    }

    //Add
    private static void addStudent() {
        System.out.print("Enter Student ID: ");
        String id = sc.next();

        System.out.print("Enter Student Name: ");
        String name = sc.next();

        System.out.print("Enter Student Age: ");
        int age = sc.nextInt();

        System.out.print("Enter Student Address: ");
        String address = sc.next();

        System.out.print("Enter Student Contact: ");
        String contact = sc.next();

        System.out.print("Enter Student Grade: ");
        int grade = sc.nextInt();

        students.add(new StudentService(id, name, age, address, contact, grade));
        System.out.println("......Student added successfully......");
    }

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n----------------- Student Management System ------------------");
            System.out.println("1. Add Student");
            System.out.println("2. Update Student");
            System.out.println("3. Delete Student");
            System.out.println("4. Exit");
            System.out.print("\nEnter choice: "+"\n");
            choice = sc.nextInt();

            switch (choice) {
                case 1 -> addStudent();
                //case 2 -> updateStudent();
                //case 3 -> deleteStudent();
                case 4 -> System.out.println("Exit...");
                default -> System.out.println("Invalid choice!");
            }

        } while (choice != 4);
    }
}
