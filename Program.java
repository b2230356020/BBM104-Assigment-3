import java.util.ArrayList;
import java.util.List;
import java.util.Map;

// The Program class represents an academic program (e.g., Bachelor of Science in CS).
public class Program {

    public String code;
    public String name;
    public String description;
    public String department;
    public String degreeLevel;
    public String totalCredits;

    // Constructor to initialize a Program object.
    public Program(String code, String name, String description, String department, String degreeLevel, String totalCredits) {

        this.code = code;
        this.name = name;
        this.description = description;
        this.department = department;
        this.degreeLevel = degreeLevel;
        this.totalCredits = totalCredits;
    }

    // This method returns formatted information about the program.
    // It also lists all course codes associated with the program by checking the course map.
    public String getProgramInfo(Map<String, Course> courses) {

        // Create a list to store course codes related to this program.
        List<String> codes = new ArrayList<String>();

        // Iterate through the course map to find courses belonging to this program.
        for(Course c : courses.values()) {

            if(c.programCode.equals(code)) {

                // Add matching course code to the list.
                codes.add(c.code);
            }
        }

        // If any related courses are found, include them in the output.
        if(codes.size() > 0) {

            String programInfo = "Program Code: " + code + "\nName: " + name + "\nDepartment: " + department + "\nDegree Level: " + degreeLevel + "\nRequired Credits: " + totalCredits + "\nCourses: {" + String.join(",", codes) + "}\n";

            return programInfo;
        }
        // If no courses are found, indicate that the course list is empty.
        else {

            String programInfo = "Program Code: " + code + "\nName: " + name + "\nDepartment: " + department + "\nDegree Level: " + degreeLevel + "\nRequired Credits: " + totalCredits + "\nCourses: -";

            return programInfo;
        }
    }
}
