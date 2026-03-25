import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.*;
import java.util.stream.Collectors;

// The Course class represents a university course and implements the Info interface.
public class Course implements Info{

    public String code;
    public String name;
    public String department;
    public String credits;
    public String semester;
    public String programCode;
    public String Instructor;
    public double grade;
    public List<String> EnrolledStudents;
    public Map<String, Integer> gradeAmount;

    // Constructor initializes course attributes and sets default values.
    public Course(String code, String name, String department, String credits, String semester, String programCode) {

        this.code = code;
        this.name = name;
        this.department = department;
        this.credits = credits;
        this.semester = semester;
        this.programCode = programCode;
        Instructor = "Not assigned";
        grade = 0.00;
        EnrolledStudents = new ArrayList<>();
        gradeAmount = new HashMap<>();

        // Initialize all possible letter grades to 0.
        List<String> gradeLetter = Arrays.asList("A1", "A2", "B1", "B2", "C1", "C2", "D1", "D2", "F3");
        for (String letter : gradeLetter) {
            gradeAmount.put(letter, 0);
        }

    }

    // Returns basic course information (without instructor or students).
    public String getInfo() {

        String courseInfo = "Course Code: " + code + "\nName: " + name + "\nDepartment: " + department + "\nCredits: " + credits + "\nSemester: " + semester + "\n";

        return courseInfo;
    }

    // Returns course instructor and enrolled students list.
    public String getcourseInfoContinue() {

        String enrolledstudents = String.join("\n", EnrolledStudents);

        if(EnrolledStudents.size() <= 0) {

            String courseInfoContinue = "Instructor: " + Instructor + "\n" + "\nEnrolled Students:\n";

            return courseInfoContinue;
        }
        else {

            String courseInfoContinue = "Instructor: " + Instructor + "\n" + "\nEnrolled Students:\n" + enrolledstudents + "\n";

            return courseInfoContinue;
        }
    }

    // Returns grade distribution and average grade for the course.
    public String getgradeInfo() {

        // Create a string of non-zero grade counts sorted alphabetically by grade.
        String sortedLetter = gradeAmount.entrySet().stream()
                .filter(entry -> entry.getValue() != 0)
                .sorted(Map.Entry.comparingByKey())
                .map(entry -> entry.getKey() + ": " + entry.getValue())
                .collect(Collectors.joining("\n"));

        // Calculate total number of graded students.
        int sum = gradeAmount.values().stream()
                .filter(value -> value != 0)
                .mapToInt(Integer::intValue)
                .sum();

        // Calculate average grade.
        double average = grade/ sum;

        // Format average to 2 decimal places using US locale.
        DecimalFormatSymbols symbols = new DecimalFormatSymbols(Locale.US);
        DecimalFormat df = new DecimalFormat("#.00", symbols);
        String formattedaverage = df.format(average);

        if(sum > 0) {

            String gradeInfo = "Grade Distribution:\n" + sortedLetter + "\n\nAverage Grade: " + formattedaverage;

            return gradeInfo;
        }
        else {

            String gradeInfo = "Grade Distribution:\n\n" + "Average Grade: " + "0.00";

            return gradeInfo;
        }
    }

    // Returns a separator line for formatting output.
    public String Moreover() {

        return "\n----------------------------------------\n";
    }

    // Returns a basic string representation of the course.
    @Override
    public String toString() {

        return "- " + name + " (" + code + ")";
    }

    // Returns a formatted string for a course completed by a student with a grade letter.
    public String toStringCompletedEnrolledCourses(String letter) {

        return "- " + name + " (" + code + "): " + letter;
    }
}
