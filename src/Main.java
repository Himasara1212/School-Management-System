import dto.StudentDto;
import dto.TeacherDto;
import dto.SubjectDto;
import logic.StudentManage;
import logic.TeacherManage;
import logic.SubjectManage;

import java.util.Random;
import java.util.Scanner;

public class Main {

    static String userName = "admin";
    static String password = "admin";
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        if (isLoginSuccess()) {
            welcome();
            mainMenu();
        } else {
            System.out.println("Invalid UserName or Password");
        }
    }

    private static boolean isLoginSuccess() {
        System.out.print("Enter Username: ");
        String username = input.next();

        System.out.print("Enter Password: ");
        String pw = input.next();

        return username.equals(userName) && pw.equals(password);
    }

    private static void welcome() {
        System.out.println("======================================");
        System.out.println("Welcome to Management System");
        System.out.println("======================================");
    }

    private static void mainMenu() {
        System.out.println("""
                1. Student Management
                2. Teacher Management
                3. Subject Management
                0. Exit
                """);

        System.out.print("Choose : ");
        int choose = input.nextInt();

        switch (choose) {
            case 1 -> studentMenu();
            case 2 -> teacherMenu();
            case 3 -> subjectMenu();
            case 0 -> System.exit(0);
            default -> {
                System.out.println("Invalid Input");
                mainMenu();
            }
        }
    }

    private static void studentMenu() {
        System.out.println("""
                1. Add Student
                2. View All Students
                0. Back
                """);

        System.out.print("Choose : ");
        int choose = input.nextInt();

        switch (choose) {
            case 1 -> createNewStudent();
            case 2 -> {
                StudentManage.viewAllStudents();
                studentMenu();
            }
            case 0 -> mainMenu();
            default -> {
                System.out.println("Invalid Input");
                studentMenu();
            }
        }
    }

    private static void teacherMenu() {
        System.out.println("""
                1. Add Teacher
                2. View All Teachers
                0. Back
                """);

        System.out.print("Choose : ");
        int choose = input.nextInt();

        switch (choose) {
            case 1 -> createNewTeacher();
            case 2 -> {
                TeacherManage.viewAllTeachers();
                teacherMenu();
            }
            case 0 -> mainMenu();
            default -> {
                System.out.println("Invalid Input");
                teacherMenu();
            }
        }
    }

    private static void subjectMenu() {
        System.out.println("""
                1. Add Subject
                2. View All Subjects
                0. Back
                """);

        System.out.print("Choose : ");
        int choose = input.nextInt();

        switch (choose) {
            case 1 -> createNewSubject();
            case 2 -> {
                SubjectManage.viewAllSubjects();
                subjectMenu();
            }
            case 0 -> mainMenu();
            default -> {
                System.out.println("Invalid Input");
                subjectMenu();
            }
        }
    }

    private static void createNewStudent() {
        String id = "Stu" + new Random().nextInt(99999);

        System.out.print("Enter Name : ");
        String name = input.next();

        System.out.print("Enter Grade : ");
        int grade = input.nextInt();

        System.out.println(StudentManage.addStudent(
                new StudentDto(id, name, grade)
        ));

        studentMenu();
    }

    private static void createNewTeacher() {
        String id = "Tea" + new Random().nextInt(99999);

        System.out.print("Enter Name : ");
        String name = input.next();

        System.out.print("Enter Subject : ");
        String subject = input.next();

        System.out.println(TeacherManage.addTeacher(
                new TeacherDto(id, name, subject)
        ));

        teacherMenu();
    }

    private static void createNewSubject() {
        String id = "Sub" + new Random().nextInt(99999);

        System.out.print("Enter Subject Name : ");
        String name = input.next();

        System.out.println(SubjectManage.addSubject(
                new SubjectDto(id, name)
        ));

        subjectMenu();
    }
}
