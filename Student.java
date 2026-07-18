public class Student {

    private int rollNo;
    private String name;
    private int marks;
    private char grade;
    private String result;

    public Student(int rollNo, String name, int marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
        calculateGrade();
    }

    public void calculateGrade() {

        if (marks >= 90)
            grade = 'A';
        else if (marks >= 80)
            grade = 'B';
        else if (marks >= 70)
            grade = 'C';
        else if (marks >= 60)
            grade = 'D';
        else
            grade = 'F';

        if (marks >= 40)
            result = "PASS";
        else
            result = "FAIL";
    }

    public int getRollNo() {
        return rollNo;
    }

    public String getName() {
        return name;
    }

    public int getMarks() {
        return marks;
    }

    public char getGrade() {
        return grade;
    }

    public String getResult() {
        return result;
    }

    public void setMarks(int marks) {
        this.marks = marks;
        calculateGrade();
    }

    public void display() {

        System.out.printf("%-10d %-20s %-10d %-10c %-10s\n",
                rollNo, name, marks, grade, result);
    }
}