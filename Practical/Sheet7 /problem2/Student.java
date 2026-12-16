public class Student {
    private String studentName;
    private int studentID;
    private double grade;

    public Student(String studentName, int studentID, double grade) {
        this.studentName = studentName;
        this.studentID = studentID;
        this.grade = grade;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public int getStudentID() {
        return studentID;
    }

    public void setStudentID(int studentID) {
        this.studentID = studentID;
    }

    public double getGrade() {
        return grade;
    }

    public void setGrade(double grade) {
        this.grade = grade;
    }

    public void updateGrade(double newGrade) {
        this.grade = newGrade;
    }

    public boolean isPassed() {
        return grade >= 50.0;
    }
}
