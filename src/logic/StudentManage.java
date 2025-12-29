package logic;

import dto.StudentDto;
import java.util.Scanner;

public class StudentManage {

    public static StudentDto[] stdentArray = new StudentDto[0];

    public static String addStudent(StudentDto student) {
        stdentArray = arrayGrow();
        stdentArray[stdentArray.length - 1] = student;
        return "Student Added Successfully!...";
    }

    private static StudentDto[] arrayGrow() {
        StudentDto[] temp = new StudentDto[stdentArray.length + 1];
        for (int i = 0; i < stdentArray.length; i++) {
            temp[i] = stdentArray[i];
        }
        return temp;
    }

    public static void updateStudent() {
        if (stdentArray.length == 0) {
            System.out.println("No Students Available");
            return;
        }

        Scanner input = new Scanner(System.in);
        System.out.print("Enter Student Id : ");
        String id = input.next();

        for (StudentDto student : stdentArray) {
            if (student.getId().equals(id)) {
                System.out.print("Enter New Name : ");
                student.setName(input.next());

                System.out.print("Enter New Grade : ");
                student.setGrade(input.nextInt());

                System.out.println("Student Updated Successfully!");
                return;
            }
        }

        System.out.println("Student Not Found!");
    }

    public static void deleteStudent() {
        if (stdentArray.length == 0) {
            System.out.println("No Students Available");
            return;
        }

        Scanner input = new Scanner(System.in);
        System.out.print("Enter Student Id : ");
        String id = input.next();

        int index = -1;
        for (int i = 0; i < stdentArray.length; i++) {
            if (stdentArray[i].getId().equals(id)) {
                index = i;
                break;
            }
        }

        if (index == -1) {
            System.out.println("Student Not Found!");
            return;
        }

        StudentDto[] temp = new StudentDto[stdentArray.length - 1];
        int j = 0;
        for (int i = 0; i < stdentArray.length; i++) {
            if (i != index) {
                temp[j++] = stdentArray[i];
            }
        }

        stdentArray = temp;
        System.out.println("Student Deleted Successfully!");
    }

    public static void viewAllStudents() {
        System.out.println("====================================");
        System.out.println("\tStudents");
        System.out.println("====================================");

        int count = 0;
        for (StudentDto student : stdentArray) {
            count++;
            System.out.println(
                    "Student Id : " + student.getId()
                            + " | Name : " + student.getName()
                            + " | Grade : " + student.getGrade()
            );
        }

        System.out.println("The Total Student Count is " + count);
        System.out.println("==================================");
    }

    public static void searchStudentByName() {
        if (stdentArray.length == 0) {
            System.out.println("No Students Available");
            return;
        }

        Scanner input = new Scanner(System.in);
        System.out.print("Enter Student Name to Search : ");
        String name = input.next();

        boolean found = false;
        for (StudentDto student : stdentArray) {
            if (student.getName().equalsIgnoreCase(name)) {
                System.out.println(
                        "Student Id : " + student.getId()
                                + " | Name : " + student.getName()
                                + " | Grade : " + student.getGrade()
                );
                found = true;
            }
        }

        if (!found) {
            System.out.println("Student Not Found!");
        }
    }
}
