
import java.util.ArrayList;

// MAIN CLASS
public class Main {

    public static void main(String[] args) {

        EnrollmentSystem system = new EnrollmentSystem();

        // Creating objects
        RegularStudent student1 =
                new RegularStudent(
                        "John",
                        20,
                        101,
                        "Computer Science"
                );

        ScholarshipStudent student2 =
                new ScholarshipStudent(
                        "Sara",
                        22,
                        102,
                        "Software Engineering",
                        5000
                );

        // Method Overloading
        student1.enrollCourse("Java Programming");
        student2.enrollCourse("Artificial Intelligence", 6);

        // Adding students
        system.addStudent(student1);
        system.addStudent(student2);

        // Runtime Polymorphism
        system.displayAllStudents();
    }
}


// BASE CLASS
class Person {

    // Encapsulation
    private String name;
    private int age;

    // Constructor
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Getters
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    // Setters
    public void setName(String name) {
        if(name != null && !name.isEmpty()) {
            this.name = name;
        }
    }

    public void setAge(int age) {
        if(age > 0) {
            this.age = age;
        }
    }

    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}


// INHERITANCE
class Student extends Person {

    private int studentId;
    private String course;

    public Student(String name,
                   int age,
                   int studentId,
                   String course) {

        super(name, age);

        this.studentId = studentId;
        this.course = course;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getCourse() {
        return course;
    }

    // METHOD OVERLOADING
    public void enrollCourse(String courseName) {

        this.course = courseName;

        System.out.println(
                getName() + " enrolled in " + courseName
        );
    }

    // OVERLOADED METHOD
    public void enrollCourse(String courseName,
                             int duration) {

        this.course = courseName;

        System.out.println(
                getName() + " enrolled in "
                        + courseName
                        + " for "
                        + duration
                        + " months"
        );
    }

    // METHOD OVERRIDING
    @Override
    public void displayInfo() {

        super.displayInfo();

        System.out.println(
                "Student ID: " + studentId
        );

        System.out.println(
                "Course: " + course
        );
    }
}


// SUBCLASS
class RegularStudent extends Student {

    public RegularStudent(String name,
                          int age,
                          int studentId,
                          String course) {

        super(name, age, studentId, course);
    }

    // RUNTIME POLYMORPHISM
    @Override
    public void displayInfo() {

        System.out.println(
                "\n=== Regular Student ==="
        );

        super.displayInfo();
    }
}


// SUBCLASS
class ScholarshipStudent extends Student {

    private double scholarshipAmount;

    public ScholarshipStudent(String name,
                              int age,
                              int studentId,
                              String course,
                              double scholarshipAmount) {

        super(name, age, studentId, course);

        this.scholarshipAmount =
                scholarshipAmount;
    }

    @Override
    public void displayInfo() {

        System.out.println(
                "\n=== Scholarship Student ==="
        );

        super.displayInfo();

        System.out.println(
                "Scholarship Amount: $"
                        + scholarshipAmount
        );
    }
}


// MANAGEMENT SYSTEM
class EnrollmentSystem {

    private ArrayList<Student> students =
            new ArrayList<>();

    public void addStudent(Student student) {

        students.add(student);
    }

    // POLYMORPHISM
    public void displayAllStudents() {

        for(Student s : students) {

            s.displayInfo();

            System.out.println(
                    "----------------------"
            );
        }
    }
}

