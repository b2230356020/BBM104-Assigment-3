import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.*;
import java.util.stream.Collectors;

// The Student class represents a student in the system and extends the abstract Persons class.
public class Student  extends Persons {

    // Maps to track the student's course information.
    public Map<String, String> enrolledCourses;                             // courseCode -> courseInfo
    public Map<String,String> gradesAmount;                                 // courseCode -> grade
    public Map<String,String> completedEnrolledCourses;                     // courseCode -> courseInfo
    public double grade;                                                    // total grade points accumulated
    public double totalCredits;                                             // total credits attempted

    // Constructor to initialize a student with personal and academic information.
    public Student (String id, String name, String email, String department) {

        super(id, name, email, department);

        this.enrolledCourses = new LinkedHashMap<>();
        this.gradesAmount = new LinkedHashMap<>();
        this.completedEnrolledCourses = new LinkedHashMap<>();
        grade = 0.00;
    }

    // Returns the student's basic information in a formatted string.
    @Override
    public String getInfo() {

        String studentInfo = "Student ID: " + id + "\nName: " + name + "\nEmail: " + email + "\nMajor: " + department + "\nStatus: Active\n";

        return studentInfo;
    }

    // Overrides toString to return a short summary of the student.
    @Override
    public String toString() {

        return "- " + name + " (ID: " + id + ")";
    }

    // Returns the list of currently enrolled courses.
    public String getEnrolledCourses() {

        if (!enrolledCourses.isEmpty()) {

            String enrolledCoursesString = enrolledCourses.entrySet().stream()
                    .sorted(Comparator.comparing(Map.Entry::getKey))
                    .map(Map.Entry::getValue)
                    .collect(Collectors.joining(System.lineSeparator()));

            String enrolledCourses = "\nEnrolled Courses:\n" + enrolledCoursesString;

            return enrolledCourses;
        }
        else {

            String enrolledCourses = "\nEnrolled Courses:";

            return enrolledCourses;
        }
    }

    // Returns the list of completed courses.
    public String getCompletedEnrolledCourses() {

        if(!completedEnrolledCourses.isEmpty()) {

            String completedEnrolledCoursesString = completedEnrolledCourses.values().stream()
                    .map(Object::toString)
                    .collect(Collectors.joining(System.lineSeparator()));

            String completedEnrolledCoureses = "\nCompleted Courses:\n" + completedEnrolledCoursesString;

            return completedEnrolledCoureses;
        }
        else {

            String completedEnrolledCourses = "\nCompleted Courses:";

            return completedEnrolledCourses;
        }
    }

    // Returns the student's GPA as a formatted string.
    public String getgradeInfo() {

        double gpa = grade / totalCredits;

        if(gpa > 0) {

            DecimalFormatSymbols symbols = new DecimalFormatSymbols(Locale.US);

            DecimalFormat df = new DecimalFormat("#.00", symbols);

            String formattedgpa = df.format(gpa);

            String gradeInfo = "\nGPA: " + formattedgpa;

            return gradeInfo;
        }
        else {

            String gradeInfo = "\nGPA: 0.00";

            return gradeInfo;
        }
    }

    // Returns a decorative separator for display formatting.
    public String Moreover() {
        return "----------------------------------------\n";
    }
}
