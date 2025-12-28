package Module;

public class Subject {
    private String SubjectID;
    private String SubjectName;
    private String TeacherID;
    private String Grade;

    public Subject(String SubjectID, String SubjectName, String TeacherID, String Grade) {
        this.SubjectID = SubjectID;
        this.SubjectName = SubjectName;
        this.TeacherID = TeacherID;
        this.Grade = Grade;
    }

    // Getters & Setters
    public void setSubjectID(String SubjectID) {
        this.SubjectID = SubjectID;
    }
    public String getSubjectID() {
        return SubjectID;
    }

    public void setSubjectName(String SubjectName) {
        this.SubjectName = SubjectName;
    }
    public String getSubjectName() {
        return SubjectName;
    }

    public void setTeacherID(String TeacherID) {
        this.TeacherID = TeacherID;
    }
    public String getTeacherID() {
        return TeacherID;
    }

    public void setGrade(String Grade) {
        this.Grade = Grade;
    }
    public String getGrade() {
        return Grade;
    }

}
