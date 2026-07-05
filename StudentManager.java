import java.util.ArrayList;

public class StudentManager {
    private ArrayList<Student> students = new ArrayList<>();

    public void addStudent(String name, int number, int grade){
        Student student = new Student(name, number, grade);
        students.add(student);
        System.out.println("Student added");
    }

    public void listStudents(){
        if(students.isEmpty()){
            System.out.println("No students found");
            return;
        }

        System.out.println("STUDENTS LIST: ");
        for(Student student : students){
            student.showInfo();
        }
    }

    public void calculateAvg(){
        if(students.isEmpty()){
            return ;
        }

        double sum = 0;
        for(Student student : students){
            sum += student.grade;
        }

        double avg = sum / students.size();

        System.out.println("Average Grade : " + avg);
    }

    public void maxGrade(){
        if(students.isEmpty()){
            return ;
        }

        Student max = students.get(0);

        for(Student student : students){
            if(student.grade > max.grade){
                max = student;
            }
    }

        System.out.println("Student with max Grade : " + max);
    }
}        
