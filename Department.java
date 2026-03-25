import java.util.Map;

// The Department class represents a university department with basic metadata.
public class Department {

    public String code;
    public String name;
    public String description;
    public String head;

    // Constructor to initialize a department.
    public Department(String code, String name, String description, String head) {

        this.code = code;
        this.name = name;
        this.description = description;
        this.head = head;
    }

    // Returns department info, including the name of the head (if assigned).
    public String getDepartmentInfo(Map<String, AcademicMember> academicMember, String head) {

        // Check if the department has a head assigned.
        if(!"Not assigned".equals(head)) {

            AcademicMember academicmember = academicMember.get(head);

            String departmentInfo = "Department Code: " + code + "\nName: " + name + "\nHead: " + academicmember.name + "\n";

            return departmentInfo;
        }
        else {

            String departmentInfo = "Department Code: " + code + "\nName: " + name + "\nHead: " + head + "\n";

            return departmentInfo;
        }
    }
}
