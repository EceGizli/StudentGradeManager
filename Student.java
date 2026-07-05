public class Student {
    String name;
    int number;
    int grade;    

    public Student(String name, int number, int grade){
        this.name = name;
        this.number = number;
        this.grade = grade;
    }

    @Override
    public String toString(){
        return "Name: " + name +
                ", Number: " + number +
                ", Grade : "+ grade;
    }

    public void showInfo(){
        System.out.println("Name   :" + name);
        System.out.println("Number :" + number);
        System.out.println("Grade  :" + grade);
    }
}
