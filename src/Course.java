import java.util.Arrays;

public class Course {
    private String courseName;
    private String instructorName;
    private Student[] students;

    public Course(){}
    public Course(String courseName, String instructorName) {
        this.courseName = courseName;
        this.instructorName = instructorName;
        this.students = new Student[0];
    }

    public Student[] getStudents(){
        return students;
    }

    public void setStudents(Student[] students){
        this.students = students;
    }

    public void addNewStudent(Student student){
        Student[] students1 =Arrays.copyOf(students, students.length+1);
        students1[students1.length-1]  = student;
       this.students = students1;
    }
}
