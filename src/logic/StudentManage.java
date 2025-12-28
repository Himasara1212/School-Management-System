package logic;

import dto.StudentDto;

public class StudentManage {
    public static  StudentDto[]  stdentArray = new StudentDto[0];
    public static String addStudent(StudentDto student) {
        //BEFORE ADD STUDENT - There need to grow The array
        stdentArray =  arrayGrow(); //Here Assign the New array returned ...  that for the Old array

        //now Here Can  add the student for the array last index...
        stdentArray[stdentArray.length-1] = student; //Last Index get By length-1
        return "Student Added Successfully!...";
    }

    private static StudentDto[] arrayGrow() {
        //Need to create the Temp Array With +1 Length have (NEW ARRAY)
        StudentDto[] temp = new StudentDto[stdentArray.length + 1];

        //NEED TO COPPY CURRENT VALUES TO New Array
        for (int i = 0; i < stdentArray.length; i++) { //HERE Iterate the Length of old array
            temp[i] = stdentArray[i]; //Here Add the Items Old array To New One
        }

        return temp; //Here Returning the New Array
    }

    public static void updateStudent(){}
    public static void deleteStudent(){}
    public static void viewAllStudents(){}
    public static void serchStudentByName(){}


}
