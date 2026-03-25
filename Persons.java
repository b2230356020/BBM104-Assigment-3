// The abstract Persons class serves as a base class for all types of people in the system (e.g., AcademicMember, Student).
// It implements the Info interface, which likely requires a method like getInfo().
public abstract class Persons implements Info {

    // Public fields to store personal information.
    public String id;
    public String name;
    public String email;
    public String department;

    // Constructor to initialize the common attributes of a person.
    public Persons(String id, String name, String email, String department) {

        this.id = id;
        this.name = name;
        this.email = email;
        this.department = department;
    }
}
