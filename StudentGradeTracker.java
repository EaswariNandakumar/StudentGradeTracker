import java.util.ArrayList;
import java.util.Scanner;

public class StudentGradeTracker {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Student> students = new ArrayList<>();

    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n========== STUDENT GRADE TRACKER ==========");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Marks");
            System.out.println("5. Delete Student");
            System.out.println("6. Average Marks");
            System.out.println("7. Highest Marks");
            System.out.println("8. Lowest Marks");
            System.out.println("9. Summary Report");
            System.out.println("10. Exit");

            System.out.print("Enter Choice : ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    updateMarks();
                    break;

                case 5:
                    deleteStudent();
                    break;

                case 6:
                    averageMarks();
                    break;

                case 7:
                    highestMarks();
                    break;

                case 8:
                    lowestMarks();
                    break;

                case 9:
                    summaryReport();
                    break;

                case 10:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (choice != 10);

    }

    static void addStudent() {

        System.out.print("Roll Number : ");
        int roll = sc.nextInt();

        sc.nextLine();

        System.out.print("Student Name : ");
        String name = sc.nextLine();

        System.out.print("Marks : ");
        int marks = sc.nextInt();

        students.add(new Student(roll, name, marks));

        System.out.println("Student Added Successfully.");
    }

    static void viewStudents() {

        if (students.isEmpty()) {
            System.out.println("No Records Found.");
            return;
        }

        System.out.printf("%-10s %-20s %-10s %-10s %-10s\n",
                "Roll", "Name", "Marks", "Grade", "Result");

        for (Student s : students)
            s.display();
    }

    static void searchStudent() {

        System.out.print("Enter Roll Number : ");
        int roll = sc.nextInt();

        for (Student s : students) {

            if (s.getRollNo() == roll) {

                System.out.println("Student Found");
                s.display();
                return;
            }
        }

        System.out.println("Student Not Found");
    }

    static void updateMarks() {

        System.out.print("Enter Roll Number : ");
        int roll = sc.nextInt();

        for (Student s : students) {

            if (s.getRollNo() == roll) {

                System.out.print("Enter New Marks : ");
                int marks = sc.nextInt();

                s.setMarks(marks);

                System.out.println("Updated Successfully.");
                return;
            }
        }

        System.out.println("Student Not Found.");
    }

    static void deleteStudent() {

        System.out.print("Enter Roll Number : ");
        int roll = sc.nextInt();

        for (Student s : students) {

            if (s.getRollNo() == roll) {

                students.remove(s);
                System.out.println("Record Deleted.");
                return;
            }
        }

        System.out.println("Student Not Found.");
    }

    static void averageMarks() {

        int total = 0;

        for (Student s : students)
            total += s.getMarks();

        double avg = (double) total / students.size();

        System.out.println("Average Marks = " + avg);
    }

    static void highestMarks() {

        Student highest = students.get(0);

        for (Student s : students) {

            if (s.getMarks() > highest.getMarks())
                highest = s;
        }

        System.out.println("Highest Scorer");

        highest.display();
    }

    static void lowestMarks() {

        Student lowest = students.get(0);

        for (Student s : students) {

            if (s.getMarks() < lowest.getMarks())
                lowest = s;
        }

        System.out.println("Lowest Scorer");

        lowest.display();
    }

    static void summaryReport() {

        System.out.println("\n========== SUMMARY ==========");

        viewStudents();

        averageMarks();

        highestMarks();

        lowestMarks();

        System.out.println("Total Students = " + students.size());
    }

}