// The AcademicMember class extends the Persons class.
// It represents a member of the academic staff and inherits common personal attributes.
public class AcademicMember extends Persons {

    // Constructor for the AcademicMember class.
    // Initializes the object with ID, name, email, and department by calling the superclass constructor.
    public AcademicMember (String id, String name, String email, String department) {

        super(id, name, email, department);
    }

    // This method returns a formatted string containing the academic member's basic information.
    public String getInfo() {

        // Construct a string with faculty ID, name, email, and department, each on a new line.
        String academicmemberInfo = "Faculty ID: " + id + "\nName: " + name + "\nEmail: " + email + "\nDepartment: " + department + "\n";

        // Return the constructed string.
        return academicmemberInfo;
    }
}
