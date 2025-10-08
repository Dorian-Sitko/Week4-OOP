package ie.atu.Week4;
import java.util.ArrayList;
import java.util.Scanner;
public class StudentApp {

    public static void main(String[] args){

        ArrayList<Student> students = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        System.out.println("How mamy students do you want to enter? ");
        int count =sc.nextInt();
        sc.nextLine();//consumes leftover newline before nextline() calls

        int i=0;
        while(i<count){
            Student student = new Student(); //creating a instance of Student object
            System.out.println("Name: ");
            String name= sc.nextLine();


            System.out.println("Email: ");
            String email= sc.nextLine();


            System.out.println("Course: ");
            String course= sc.nextLine();

            //set names,
            student.setName(name);
            student.setEmail(email);
            student.setCourse(course);
            students.add(student);
            i++;

        }
        System.out.println("Student List:");
        for(Student s : students) {
            System.out.println(s);
        }

    }

}
