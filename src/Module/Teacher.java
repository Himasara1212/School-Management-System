package Module;

public class Teacher {
    private String TeacherID;
    private String Name;
    private String Subject;
    private String Contact;

    public Teacher(String TeacherID, String Name, String Subject, String Contact) {
        this.TeacherID = TeacherID;
        this.Name = Name;
        this.Subject = Subject;
        this.Contact = Contact;
    }

    // Getters & Setters
    public void setTeacherID(String TeacherID) {
        this.TeacherID = TeacherID;
    }
    public String getTeacherID() {
        return TeacherID;
    }

    public void setName(String Name) {
        this.Name = Name;
    }
    public String getName() {
        return Name;
    }

    public void setSubject(String Subject) {
        this.Subject = Subject;
    }
    public String getSubject() {
        return Subject;
    }

    public void setContact(String Contact) {
        this.Contact = Contact;
    }
    public String getContact() {
        return Contact;
    }
}
