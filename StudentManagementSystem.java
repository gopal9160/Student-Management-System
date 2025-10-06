import java.util.*;

// ABSTRACT CLASS
abstract class Person {
    protected int id;
    protected String name;
    abstract void getRole();
}

// INHERITANCE + ENCAPSULATION
class Student extends Person {
    private String course;
    private double marks;
    private static int studentCount = 0;  // STATIC variable
    public final String INSTITUTE = "Parul University"; // FINAL variable

    // CONSTRUCTOR
    public Student(int id, String name, String course, double marks) {
        this.id = id;
        this.name = name;
        this.course = course;
        this.marks = marks;
        studentCount++;
    }

    // GETTERS & SETTERS
    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }

    public double getMarks() { return marks; }
    public void setMarks(double marks) { this.marks = marks; }

    public static int getStudentCount() { return studentCount; }

    @Override
    public void getRole() {
        System.out.println("Role: Student");
    }

    // POLYMORPHISM
    public void displayDetails() {
        System.out.println(id + " | " + name + " | " + course + " | " + marks);
    }

    // GC()
    @Override
    protected void finalize() throws Throwable {
        System.out.println("Garbage Collected Student: " + name);
    }
}

// COLLECTIONS + EXCEPTION HANDLING
class StudentManager {
    private List<Student> studentList = new ArrayList<>();

    public void addStudent(Student s) {
        studentList.add(s);
        System.out.println("Student added successfully.");
    }

    public void displayAllStudents() {
        if (studentList.isEmpty()) {
            System.out.println("No students found.");
        } else {
            System.out.println("\n--- Student List ---");
            for (Student s : studentList) {
                s.displayDetails();
            }
            System.out.println("Total Students: " + Student.getStudentCount());
        }
    }

    public void searchStudentById(int id) {
        try {
            boolean found = false;
            for (Student s : studentList) {
                if (s.id == id) {
                    s.displayDetails();
                    found = true;
                }
            }
            if (!found) throw new NoSuchElementException("Student ID not found");
        } catch (NoSuchElementException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

// MAIN DRIVER CLASS
public class StudentManagementSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentManager manager = new StudentManager();

        while (true) {
            System.out.println("\n1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    try {
                        System.out.print("Enter ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();
                        System.out.print("Enter Course: ");
                        String course = sc.nextLine();
                        System.out.print("Enter Marks: ");
                        double marks = sc.nextDouble();

                        Student s = new Student(id, name, course, marks);
                        manager.addStudent(s);
                    } catch (InputMismatchException e) {
                        System.out.println("Invalid input. Please enter valid data.");
                        sc.nextLine(); // clear buffer
                    }
                    break;

                case 2:
                    manager.displayAllStudents();
                    break;

                case 3:
                    System.out.print("Enter Student ID to search: ");
                    int idSearch = sc.nextInt();
                    manager.searchStudentById(idSearch);
                    break;

                case 4:
                    System.gc(); // Calls Garbage Collector
                    System.out.println("Exiting program...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
