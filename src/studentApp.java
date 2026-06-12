import java.util.Scanner;

public class studentApp {
    public static void main(String[] args){

        // Ask how  many students
        System.out.println("Enter number of new students to enroll: ");
        Scanner input = new Scanner(System.in);
        int numOfStudents = input.nextInt();
        Student[] students = new Student[numOfStudents]; // Array of objects

        for(int i = 0; i < numOfStudents; i++){
            students[i] = new Student();
            students[i].enroll();
            students[i].payTuition();
            System.out.println(students[i].showInfo());
        }

    }
}
