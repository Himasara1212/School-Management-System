package logic;

import dto.SubjectDto;

public class SubjectManage {

    public static SubjectDto[] subjectArray = new SubjectDto[0];

    public static String addSubject(SubjectDto subject) {
        subjectArray = arrayGrow();
        subjectArray[subjectArray.length - 1] = subject;
        return "Subject Added Successfully!...";
    }

    private static SubjectDto[] arrayGrow() {
        SubjectDto[] temp = new SubjectDto[subjectArray.length + 1];
        for (int i = 0; i < subjectArray.length; i++) {
            temp[i] = subjectArray[i];
        }
        return temp;
    }

    public static void updateSubject() {
    }

    public static void deleteSubject() {
    }

    public static void viewAllSubjects() {
        System.out.println("====================================");
        System.out.println("\tSubjects");
        System.out.println("====================================");

        int count = 0;
        for (SubjectDto subject : subjectArray) {
            count++;
            System.out.println(
                    "Subject Id : " + subject.getId()
                            + " | Name : " + subject.getName()
            );
        }

        System.out.println("The Total Subject Count is " + count);
        System.out.println("====================================");
    }

    public static void searchSubjectByName() {
    }
}
