package ie.atu.Week4;
import java.util.ArrayList;
import java.util.Scanner;
public class StudentApp {
    ArrayList<Student> students = new ArrayList<>();
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        //creating a instance of Student
        Student student = new Student();

        System.out.println("How mamy students do you want to enter? ");
        int count =sc.nextInt();
        sc.nextLine();//consumes leftover newline before nextline() calls

        int i=0;
        while(i<count){
            System.out.println("Name: ");
            String Name= sc.nextLine();


            System.out.println("Email: ");
            String Email= sc.nextLine();


            System.out.println("Course: ");
            String Course= sc.nextLine();
            i++;

        }

    }

}
