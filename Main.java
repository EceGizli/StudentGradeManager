import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        StudentManager manager = new StudentManager();

        int choice;

        while(true){
            System.out.println("\n--STUDENT GRADE MANAGER--");
            System.out.println("1) Add Student");
            System.out.println("2) List Students");
            System.out.println("3) Calculate Average");
            System.out.println("4) Maximum Grade");
            System.out.println("5) Exit");

            System.out.print("Your choice: ");
            choice = sc.nextInt();

            switch(choice){
                 case 1:
                    sc.nextLine();
                    System.out.print("Student Name: ");
                    String name = sc.nextLine();
                    System.out.print("Student Number: ");
                    int number = sc.nextInt();
                    System.out.print("Student Grade: ");
                    int grade = sc.nextInt();
                    manager.addStudent(name, number, grade);
                    break;

                case 2:
                    manager.listStudents();
                    break;

                case 3:
                    manager.calculateAvg();
                    break;

                case 4:
                    manager.maxGrade();
                    break;

                case 5:
                    System.out.println("Program terminated.");
                    sc.close();
                    return;

                default:

                    System.out.println("Try again : ");

            }
            }
        }
}