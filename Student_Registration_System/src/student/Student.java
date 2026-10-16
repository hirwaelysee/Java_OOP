package student;

public class Student {
    private int studentID;
    private String studentName;
    private int age;
    private String department;
    private double[] marks;

    public Student(int StudentID, String studentName, int age, String department, double[] marks){
        this.studentID = StudentID;
        this.studentName = studentName;
        this.age = age;
        this.department = department;
        this.marks = marks;
    }

    // getters and setter for the studentID
    public int getStudentID() {
        return studentID;
    }

    public void setStudentID(int studentID) {
        this.studentID = studentID;
    }

    // getters and setter for the studentName
    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    // getters and setter for the studentAge
    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    // getters and setter for the studentDepartment
    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    // getter for marks
    public void setMarks(double[] marks) {
        this.marks = marks;
    }
    //setter for marks
    public double[] getMarks() {
        return this.marks;
    }

    //calculate the total marks
    public double calculateTotalMarks(){
        double sum = 0;
        for(int mark=0; mark<this.marks.length; mark++){
            sum += this.marks[mark];
        }
        return sum;
    }

    // calculate the average marks
    public double calculateAverageMarks(){
        return calculateTotalMarks()/this.marks.length;
    }

    // display all the student information
    public void displayStudentInformation(){
        System.out.println("===========================================");
        System.out.println("Student ID: " + this.studentID);
        System.out.println("Student Name: " + this.studentName);
        System.out.println("Age: " + this.age);
        System.out.println("Department: " + this.department);

        System.out.println("Student Marks");
        for(int mark=0; mark<this.marks.length; mark++){
            System.out.println("The "+ (mark+1) +" mark are "+ this.marks[mark]);
        }
        System.out.println("Total Marks: " + calculateTotalMarks());
        System.out.println("Average Marks: " + calculateAverageMarks());
        System.out.println("============================================");
        //end for student information
    }
}

