package Module;

public class Student {
    private String id;
    private String Name;
    private int Age;
    private String Address;
    private String Contact;
    private String Grade;

    Student(String id, String Name,int Age, String Address, String Grade, String Contact) {
        this.id = id;
        this.Name = Name;
        this.Age = Age;
        this.Address = Address;
        this.Contact = Contact;
        this.Grade = Grade;
    }

    //Getters & SEtters
    public void setId(String id){
        this.id = id;
    }
    public String getId() {
        return id;
    }

    public void setName(String Name){
        this.Name = Name;
    }
    public String getName(){
        return Name;
    }

    public void setAge(int Age){
        this.Age = Age;
    }
    public int getAge(){
        return Age;
    }

    public void setAddress(String Address){
        this.Address = Address;
    }
    public String getAddress(){
        return Address;
    }

    public void setContact(String Contact){
        this.Contact = Contact;
    }
    public String getContact(){
        return Contact;
    }

    public void setGrade(String Grade){
        this.Grade = Grade;
    }
    public String getGrade(){
        return Grade;
    }

}


