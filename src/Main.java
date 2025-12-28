import dto.StudentDto;
import logic.StudentManage;

import java.util.Random;
import java.util.Scanner;

public class Main {
    static Scanner input = new Scanner(System.in);
    public static void main(String[] args) {
        //Mehanin Input eka gannawa
        wellcome();
        menu();
    }

    private static void menu() {
        System.out.println("1. Add Student\n2. Update Student\n3. Delete Student\n4. Show All Students");
        System.out.print("\nChoose The Number : ");

        int choose = input.nextInt();
        switch (choose) {
            case 1->{
                //Methanadi User Inputs Ganna ne Ona
                createNewStudent();
            }
            case 2->{}
            case 3->{}
            case 4->{}
            default ->{
                System.out.println("Invalid Input");
            }
        }
    }

    private static void createNewStudent() {
        String id = "Stu" + new Random().nextInt(99999);

        System.out.print("\nEnter Name : ");
        String name = input.next();

        System.out.print("Enter Grade : ");
        int grade = input.nextInt();

        System.out.println(StudentManage.addStudent(new StudentDto(id, name, grade)));
    }

    private static void wellcome() {
        System.out.println("======================================");
        System.out.println("Welcome to Student Management System");
        System.out.println("======================================");
    }


}
