package logic;

import dto.TeacherDto;

public class TeacherManage {

    public static TeacherDto[] teacherArray = new TeacherDto[0];

    public static String addTeacher(TeacherDto teacher) {
        teacherArray = arrayGrow();
        teacherArray[teacherArray.length - 1] = teacher;
        return "Teacher Added Successfully!...";
    }

    private static TeacherDto[] arrayGrow() {
        TeacherDto[] temp = new TeacherDto[teacherArray.length + 1];
        for (int i = 0; i < teacherArray.length; i++) {
            temp[i] = teacherArray[i];
        }
        return temp;
    }

    public static void updateTeacher() {
    }

    public static void deleteTeacher() {
    }

    public static void viewAllTeachers() {
        System.out.println("====================================");
        System.out.println("\tTeachers");
        System.out.println("====================================");

        int count = 0;
        for (TeacherDto teacher : teacherArray) {
            count++;
            System.out.println(
                    "Teacher Id : " + teacher.getId()
                            + " | Name : " + teacher.getName()
                            + " | Subject : " + teacher.getSubject()
            );
        }

        System.out.println("The Total Teacher Count is " + count);
        System.out.println("====================================");
    }

    public static void searchTeacherByName() {
    }
}
