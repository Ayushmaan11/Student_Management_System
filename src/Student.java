import java.util.Scanner;

public class Student {


    private String firstName;
    private String lastName;
    private int gradeYear;
    private String studentId;
    private String courses = "";
    private int tuitionBalance = 0 ;
    private static int costOfCourse = 600;
    private static int id = 1000;

    // Constructor that props the name and year
    public Student(){
        Scanner in = new Scanner(System.in);
        System.out.println("Enter First Name: ");
        this.firstName = in.nextLine();
        System.out.println("Enter Last Name: ");
        this.lastName = in.nextLine();
        System.out.println("1 - Freshman\n2 - Sophomore\n3 - Junior\n4 - Senior\nEnter Student year:");
        this.gradeYear = in.nextInt();

        setStudentId();


    }

    // Generate ID
    private void setStudentId(){
        //Grade level + static id
        id++;
        this.studentId =  gradeYear + "" + id;
    }
    // Enroll Courses
    public void enroll(){
        // get inside a loop, user hits 0
        do {
            System.out.println("Enter the course to enroll (Q to quit)");
            Scanner in = new Scanner(System.in);
            String course = in.nextLine();
            if (!course.equals("Q")) {
                courses = courses + " " + course;
                tuitionBalance += costOfCourse;
            }
            else{
                break;
            }
        }while(1 != 0);

        System.out.println("TUITION BALANCE: " + tuitionBalance);
    }

    // view balance
    public void viewBalance() {
        System.out.println("Your Balance is: "+tuitionBalance);
    }
    // Pay Tuition
    public void payTuition(){
        System.out.println("Enter your payment amount: ");
        Scanner in = new Scanner(System.in);
        int payment =  in.nextInt();
        tuitionBalance =  tuitionBalance - payment;
        System.out.println("Thank you for your payment of $"+ payment);
        viewBalance();
    }
    
    // show student status
    public String showInfo() {
        return "Name: " + firstName + lastName +
                "\nGrade Level: " + gradeYear +
                "\nCourses Enrolled: " + courses +
                "\nBalance" + tuitionBalance;
    }
}
