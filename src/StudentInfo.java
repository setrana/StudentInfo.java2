import java.util.Scanner;
import java.util.logging.Level;

public class StudentInfo {

    static void main( String[] args) {

        Scanner input = new Scanner(System.in);

        //Declare variable
        String fullname;
        String indexnumber;
        int age;
        char gender;
        String department;
        int level;
        double gpa;

        //Collect user input
        System.out.println("Enter full name");
        fullname = input.nextLine();

        System.out.println("Enter index number");
        indexnumber = input.nextLine();

        System.out.println("Enter Age");
        age = input.nextInt();

        System.out.println("Enter Gender");
        gender = input.next().charAt(0);

        input.nextLine(); // Clear Buffer

        System.out.print("Enter Level");
        level = input.nextInt();

        System.out.print("Enter GPA");
        gpa = input.nextDouble();

        // Determine adult status
        String adultStatus;
        if (age >= 18) {
            adultStatus = "YES";
        } else {
            adultStatus = "NO";

            // Determine academic classification
            String academicClass;
            if (gpa >= 3.5 && gpa <= 4.0) {
                academicClass = "First Class";
            } else if (gpa >= 3.0) {
                academicClass = "Second Class Upper";
            } else if (gpa >= 2.5) {
                academicClass = "Pass";
            }

            // Display student profile
//          System.out.println("\n===== STUDENT PROFILE =====);
            System.out.println("Name: " + fullname);
            System.out.println("Index:" + indexnumber);
            System.out.println("Age:" + age);
            System.out.println("Gender:" + gender);
            System.out.println("Department:" + department);
            System.out.println("level:" + level);
            System.out.println();
            System.out.println("Adult Status:" + adultStatus);
            System.out.println("Academic Class:" + academicClass);
            System.out.println("============================");

            input.close();

        }



    }

