import java.util.ArrayList;
import java.util.Scanner;

class Student {
    private int studentId;
    private String studentName;
    private double studentMarks;

    public Student(int studentId, String studentName, double studentMarks) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.studentMarks = studentMarks;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public double getStudentMarks() {
        return studentMarks;
    }

    public void setStudentMarks(double studentMarks) {
        this.studentMarks = studentMarks;
    }

    @Override
    public String toString() {
        return "Student{" +
                "studentId=" + studentId +
                ", studentName='" + studentName + '\'' +
                ", studentMarks=" + studentMarks +
                '}';
    }
}
public class StudentManagement {
     static Scanner scan = new Scanner(System.in);
     static ArrayList<Student> students = new ArrayList<>();
    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("--- Student Management Menu ---");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = scan.nextInt();
            scan.nextLine();
            switch (choice) {
                case 1 : addStudent(); break;
                case 2 : viewStudents(); break;
                case 3 : updateStudent();break;
                case 4 : deleteStudent();break;
                case 5 : System.out.println("Exiting!...");
                default : System.out.println("Invalid choice!..");
            }
        } while (choice != 5);
    }
      public static void addStudent() {
        System.out.print("Enter Student ID: ");
        int id = scan.nextInt();
        scan.nextLine();

        System.out.print("Enter Student Name: ");
        String name = scan.nextLine();

        System.out.print("Enter Student Marks: ");
        double marks = scan.nextDouble();

        students.add(new Student(id, name, marks));
        System.out.println("New Student added successfully!");
    }
    private static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No Student Declared!...");
            return;
        }

        System.out.println("--- All Student List ---");
        int count=0;
        for(Student stu : students){
            count=students.size();
        }
        System.out.println("Total Number of Students "+count);
        for (Student stu : students) {
            System.out.println("------------------------------");
            System.out.println("Student Id : "+stu.getStudentId());
            System.out.println("Student Name : "+stu.getStudentName());
            System.out.println("Student Marks : "+stu.getStudentMarks());
            System.out.println("------------------------------");
        }
    }
    private static void updateStudent() {
        System.out.print("Enter Student ID to Update Student : ");
        int id = scan.nextInt();
        scan.nextLine();

        for (Student s : students) {
            if (s.getStudentId() == id) {
                System.out.print("Enter Student New Name: ");
                String newStudentName = scan.nextLine();

                System.out.print("Enter Student New marks: ");
                double newStudentMarks = scan.nextDouble();

                s.setStudentName(newStudentName);
                s.setStudentMarks(newStudentMarks);

                System.out.println("Student Updated Successfully!");
                return;
            }
        }

    }

    private static void deleteStudent() {
        System.out.print("Enter ID to delete the Student: ");
        int id = scan.nextInt();

        for (Student stu : students) {
            if (stu.getStudentId() == id) {
                students.remove(stu);
                System.out.println("Student removed successfully!");
                return;
            }
        }

    }
}
