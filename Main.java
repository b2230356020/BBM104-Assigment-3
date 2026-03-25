import java.io.*;
import java.util.*;

public class Main {
    // Maps for academic members, students, departments, programs, and courses
    static Map<String, AcademicMember> academicMember = new LinkedHashMap<>();
    static Map<String, Student> students = new LinkedHashMap<>();
    static Map<String, Department> departments = new TreeMap<>();
    static Map<String, Program> programs = new LinkedHashMap<>();
    static Map<String, Course> courses = new LinkedHashMap<>();

    // List to store output lines
    static List<String> outputLines = new ArrayList<>();

    // Method to read persons from file
    public static void readPersons(String filename) throws IOException {

        BufferedReader br = new BufferedReader(new FileReader(filename));
        String line;

        while ((line = br.readLine()) != null) {

            try {
                String[] parts = line.split(",");

                String userType = parts[0];

                if (userType.equals("F")) {

                    // Create academic member and add to map
                    AcademicMember AcademicMember = new AcademicMember(parts[1], parts[2], parts[3], parts[4]);
                    academicMember.put(parts[1], AcademicMember);
                }
                else if (userType.equals("S")) {

                    // Create student and add to map
                    Student Student = new Student(parts[1], parts[2], parts[3], parts[4]);
                    students.put(parts[1], Student);
                }
                else {

                    // Throw exception if person type is invalid
                    throw new InvalidPersonException();
                }
            }
            catch (InvalidPersonException e) {

                // Add error message to output
                outputLines.add("Invalid Person Type");
            }
        }
        br.close();
    }

    // Method to read departments from file
    public static void readDepartments(String filename) throws IOException {

        BufferedReader br = new BufferedReader(new FileReader(filename));
        String line;

        while ((line = br.readLine()) != null) {

            try {

                String[] parts = line.split(",");

                // Check if department head exists in academic members
                if(academicMember.containsKey(parts[3])) {

                    Department department = new Department(parts[0], parts[1], parts[2], parts[3]);

                    departments.put(parts[0], department);
                }
                else {

                    // Assign "Not assigned" if head not found and throw exception
                    Department department = new Department(parts[0], parts[1], parts[2], "Not assigned");
                    departments.put(parts[0], department);
                    throw new DepartmentException("Academic Member Not Found with ID " + parts[3]);

                }
            }
            catch (DepartmentException e) {

                // Add exception message to output
                outputLines.add(e.getMessage());
            }
        }
    }

    // Method to read programs from file
    public static void readPrograms(String filename) throws IOException {

        BufferedReader br = new BufferedReader(new FileReader(filename));
        String line;

        while ((line = br.readLine()) != null) {

            String[] parts = line.split(",");

            // Create a Program object and add it to the programs map
            Program program = new Program(parts[0], parts[1], parts[2], parts[3], parts[4], parts[5]);
            programs.put(parts[0], program);
        }
    }

    // Method to read courses from file
    public static void readCourses(String filename) throws IOException {

        BufferedReader br = new BufferedReader(new FileReader(filename));
        String line;

        while ((line = br.readLine()) != null) {

            try {

                String[] parts = line.split(",");

                // Check if the program code exists before adding the course
                if(programs.containsKey(parts[5])) {

                    Course course = new Course(parts[0], parts[1], parts[2], parts[3], parts[4], parts[5]);

                    courses.put(parts[0], course);
                }
                else {

                    // Throw exception if the program is not found
                    throw new ProgramException("Program " + parts[5] + " Not Found");
                }
            }
            catch(ProgramException e) {

                // Add exception message to output
                outputLines.add(e.getMessage());
            }
        }
    }

    // Method to read course assignments (assign instructors and enroll students)
    public static void readAssigments(String filename) throws IOException {

        BufferedReader br = new BufferedReader(new FileReader(filename));
        String line;

        while ((line = br.readLine()) != null) {

            try {

                String[] parts = line.split(",");

                String userType = parts[0];

                if (userType.equals("F")) {

                    // Assign instructor to course if both exist
                    if(academicMember.containsKey(parts[1]) && courses.containsKey(parts[2])) {

                        Course course = courses.get(parts[2]);

                        AcademicMember academicmember = academicMember.get(parts[1]);

                        course.Instructor = academicmember.name;
                    }
                    else if(!academicMember.containsKey(parts[1])) {

                        // Throw exception if academic member not found
                        throw new InvalidPersonException("Academic Member Not Found with ID " + parts[1]);
                    }

                    else if (!courses.containsKey(parts[2])) {

                        // Throw exception if course not found
                        throw new CourseException("Course " + parts[2] + " Not Found");
                    }
                }
                else if (userType.equals("S")) {

                    // Enroll student to course if both exist
                    if(students.containsKey(parts[1]) && courses.containsKey(parts[2])) {

                        Course course = courses.get(parts[2]);

                        Student student = students.get(parts[1]);

                        course.EnrolledStudents.add(String.valueOf(student));

                        student.enrolledCourses.put(parts[2], String.valueOf(course));
                    }
                    else if(!students.containsKey(parts[1])) {

                        // Throw exception if student not found
                        throw new InvalidPersonException("Student Not Found with ID " + parts[1]);
                    }
                    else if (!courses.containsKey(parts[2])) {

                        // Throw exception if course not found
                        throw new CourseException("Course " + parts[2] + " Not Found");
                    }
                }
            }
            catch (InvalidPersonException e) {

                // Add exception message to output
                outputLines.add(e.getMessage());
            }
            catch (CourseException e) {

                // Add exception message to output
                outputLines.add(e.getMessage());
            }
        }
    }

    // Method to read grades from file and update students and courses accordingly
    public static void readGrades(String filename) throws IOException {

        BufferedReader br = new BufferedReader(new FileReader(filename));
        String line;

        while ((line = br.readLine()) != null) {

            try {

                String[] parts = line.split(",");

                // Set of valid grade letters
                Set<String> validGrades = new HashSet<>(Arrays.asList("A1", "A2", "B1", "B2", "C1", "C2", "D1", "D2", "F3"));

                // Check if student, course exist and grade is valid
                if(students.containsKey(parts[1]) && courses.containsKey(parts[2]) && validGrades.contains(parts[0])) {

                    Student student = students.get(parts[1]);

                    Course course = courses.get(parts[2]);

                    // Update course and student information based on grade
                    switch (parts[0]) {

                        case "A1":

                            course.grade += 4.00;

                            int current = course.gradeAmount.get(parts[0]);

                            course.gradeAmount.put(parts[0], current + 1);

                            student.enrolledCourses.remove(parts[2]);

                            student.completedEnrolledCourses.put(parts[2], course.toStringCompletedEnrolledCourses(parts[0]));

                            student.grade += 4.00 * Double.parseDouble(course.credits);

                            student.totalCredits += Double.parseDouble(course.credits);

                            break;

                        case "A2":

                            course.grade += 3.50;

                            current = course.gradeAmount.get(parts[0]);

                            course.gradeAmount.put(parts[0], current + 1);

                            student.enrolledCourses.remove(parts[2]);

                            student.completedEnrolledCourses.put(parts[2], course.toStringCompletedEnrolledCourses(parts[0]));

                            student.grade += 3.50 * Double.parseDouble(course.credits);

                            student.totalCredits += Double.parseDouble(course.credits);

                            break;

                        case "B1":

                            course.grade += 3.00;

                            current = course.gradeAmount.get(parts[0]);

                            course.gradeAmount.put(parts[0], current + 1);

                            student.enrolledCourses.remove(parts[2]);

                            student.completedEnrolledCourses.put(parts[2], course.toStringCompletedEnrolledCourses(parts[0]));

                            student.grade += 3.00 * Double.parseDouble(course.credits);

                            student.totalCredits += Double.parseDouble(course.credits);

                            break;

                        case "B2":

                            course.grade += 2.50;

                            current = course.gradeAmount.get(parts[0]);

                            course.gradeAmount.put(parts[0], current + 1);

                            student.enrolledCourses.remove(parts[2]);

                            student.completedEnrolledCourses.put(parts[2], course.toStringCompletedEnrolledCourses(parts[0]));

                            student.grade += 2.50 * Double.parseDouble(course.credits);

                            student.totalCredits += Double.parseDouble(course.credits);

                            break;

                        case "C1":

                            course.grade += 2.00;

                            current = course.gradeAmount.get(parts[0]);

                            course.gradeAmount.put(parts[0], current + 1);

                            student.enrolledCourses.remove(parts[2]);

                            student.completedEnrolledCourses.put(parts[2], course.toStringCompletedEnrolledCourses(parts[0]));

                            student.grade += 2.00 * Double.parseDouble(course.credits);

                            student.totalCredits += Double.parseDouble(course.credits);

                            break;

                        case "C2":

                            course.grade += 1.50;

                            current = course.gradeAmount.get(parts[0]);

                            course.gradeAmount.put(parts[0], current + 1);

                            student.enrolledCourses.remove(parts[2]);

                            student.completedEnrolledCourses.put(parts[2], course.toStringCompletedEnrolledCourses(parts[0]));

                            student.grade += 1.50 * Double.parseDouble(course.credits);

                            student.totalCredits += Double.parseDouble(course.credits);

                            break;

                        case "D1":

                            course.grade += 1.00;

                            current = course.gradeAmount.get(parts[0]);

                            course.gradeAmount.put(parts[0], current + 1);

                            student.enrolledCourses.remove(parts[2]);

                            student.completedEnrolledCourses.put(parts[2], course.toStringCompletedEnrolledCourses(parts[0]));

                            student.grade += 1.00 * Double.parseDouble(course.credits);

                            student.totalCredits += Double.parseDouble(course.credits);

                            break;

                        case "D2":

                            course.grade += 0.50;

                            current = course.gradeAmount.get(parts[0]);

                            course.gradeAmount.put(parts[0], current + 1);

                            student.enrolledCourses.remove(parts[2]);

                            student.completedEnrolledCourses.put(parts[2], course.toStringCompletedEnrolledCourses(parts[0]));

                            student.grade += 0.50 * Double.parseDouble(course.credits);

                            student.totalCredits += Double.parseDouble(course.credits);

                            break;

                        case "F3":

                            current = course.gradeAmount.get(parts[0]);

                            course.gradeAmount.put(parts[0], current + 1);

                            student.enrolledCourses.remove(parts[2]);

                            student.completedEnrolledCourses.put(parts[2], course.toStringCompletedEnrolledCourses(parts[0]));

                            student.totalCredits += Double.parseDouble(course.credits);

                            break;

                        default:

                            break;
                    }
                }
                else if(!students.containsKey(parts[1])) {

                    // Throw exception if student not found
                    throw new InvalidPersonException("Student Not Found with ID " + parts[1]);
                }

                else if(!courses.containsKey(parts[2])) {

                    // Throw exception if course not found
                    throw new CourseException("Course " + parts[2] + " Not Found");
                }
                else if(!validGrades.contains(parts[0])) {

                    // Throw exception if grade is invalid
                    throw new InvalidGradeException("Grade " + parts[3] + " Not Found");
                }
            }
            catch (InvalidPersonException e) {

                // Add exception messages to output list
                outputLines.add(e.getMessage());
            }
            catch (CourseException e) {

                // Add exception messages to output list
                outputLines.add(e.getMessage());
            }
            catch (InvalidGradeException e) {

                // Add exception messages to output list
                outputLines.add(e.getMessage());
            }
        }
    }

    // Method to write all outputLines to a file
    public static void writeOutput(String filename) throws IOException {

        BufferedWriter bw = new BufferedWriter(new FileWriter(filename));

        // Write each line to output file
        for (String s : outputLines) {
            bw.write(s);
            bw.newLine();
        }
        bw.close();
    }

    public static void main(String[] args) {

        try {

            // Reading inputs and adding corresponding messages to output
            outputLines.add("Reading Person Information");

            readPersons(args[0]);

            outputLines.add("Reading Departments");

            readDepartments(args[1]);

            outputLines.add("Reading Programs");

            readPrograms(args[2]);

            outputLines.add("Reading Courses");

            readCourses(args[3]);

            outputLines.add("Reading Course Assignments");

            readAssigments(args[4]);

            outputLines.add("Reading Grades");

            readGrades(args[5]);

            // Printing Academic Members info header
            outputLines.add("----------------------------------------");
            outputLines.add(String.format("%28s","Academic Members"));
            outputLines.add("----------------------------------------");

            // Add info of each academic member
            for (AcademicMember academicmember : academicMember.values()) {

                outputLines.add(academicmember.getInfo());
            }

            // Printing Students info header
            outputLines.add("----------------------------------------\n");
            outputLines.add("----------------------------------------");
            outputLines.add(String.format("%24s","STUDENTS"));
            outputLines.add("----------------------------------------");

            // Add info of each student
            for (Student student : students.values()) {

                outputLines.add(student.getInfo());
            }

            // Printing Departments info header
            outputLines.add("----------------------------------------\n");
            outputLines.add("---------------------------------------");
            outputLines.add(String.format("%25s","DEPARTMENTS"));
            outputLines.add("---------------------------------------");

            // Add info of each department including its head
            for(Department department : departments.values()) {

                outputLines.add(department.getDepartmentInfo(academicMember, department.head));
            }

            // Printing Programs info header
            outputLines.add("----------------------------------------\n");
            outputLines.add("--------------------------------------");
            outputLines.add(String.format("%24s","PROGRAMS"));
            outputLines.add("---------------------------------------");

            // Print programs in reverse order of keys
            List<String> keys = new ArrayList<>(programs.keySet());
            for (int i = keys.size() - 1; i >= 0; i--){

                String key = keys.get(i);

                Program program = programs.get(key);

                outputLines.add(program.getProgramInfo(courses));
            }

            // Printing Courses info header
            outputLines.add("----------------------------------------\n");
            outputLines.add("---------------------------------------");
            outputLines.add(String.format("%23s","COURSES"));
            outputLines.add("---------------------------------------");

            // Sort courses by code before printing
            List<Course> sortedCourses = new ArrayList<>(courses.values());
            sortedCourses.sort(Comparator.comparing(c -> c.code));

            // For each sorted course print detailed report
            for(Course c : sortedCourses) {

                outputLines.add(c.getInfo());
            }

            // Printing Course Reports header
            outputLines.add("----------------------------------------\n");
            outputLines.add("----------------------------------------");
            outputLines.add(String.format("%27s","COURSE REPORTS"));
            outputLines.add("----------------------------------------");

            // For each sorted course print detailed report
            for(Course c : sortedCourses) {

                outputLines.add(c.getInfo());

                outputLines.add(c.getcourseInfoContinue());

                outputLines.add(c.getgradeInfo());

                outputLines.add(c.Moreover());
            }

            // Remove the last separator line to avoid extra blank line
            outputLines.remove(outputLines.size() - 1);

            // Printing Student Reports header
            outputLines.add("\n\n----------------------------------------");
            outputLines.add("\n----------------------------------------");
            outputLines.add(String.format("%27s", "STUDENT REPORTS"));
            outputLines.add("----------------------------------------");

            // For each student print detailed report
            for (Student student : students.values()) {

                outputLines.add(student.getInfo());

                outputLines.add(student.getEnrolledCourses());

                outputLines.add(student.getCompletedEnrolledCourses());

                outputLines.add(student.getgradeInfo());

                outputLines.add(student.Moreover());
            }

            outputLines.remove(outputLines.size() - 1);

            outputLines.add("\n----------------------------------------");

            // Write everything to output file
            writeOutput(args[6]);
        }
        catch (Exception e) {

            e.printStackTrace();
        }
    }
}