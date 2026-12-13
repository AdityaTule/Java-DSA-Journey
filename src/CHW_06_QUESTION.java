import javax.print.DocFlavor;
import java.util.Scanner;

public class CHW_06_QUESTION {
    static void main() {
        System.out.println ("Taking input from user!");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter marks of subject 1:");
        int a = sc.nextInt();
        System.out.println("Enter marks of subject 2:");
        int b = sc.nextInt();
        System.out.println("Enter marks of subject 3:");
        int c = sc.nextInt();
        System.out.println("Enter marks of subject 4:");
        int d = sc.nextInt();
        System.out.println("Enter marks of subject 5:");
        int e = sc.nextInt();
        int sum = a+b+c+d+e;
        System.out.println("Sum of all marks");
        System.out.println(sum);
        double percentage = (sum/500.0)*100;
        System.out.println("Total percentage:"+percentage+"%");

        // write a program to sum three numbers in java

        System.out.println("TAKING INPUT FROM USER :");
     Scanner ag = new Scanner(System.in);
        System.out.println("Enter First Number:");
                int x= ag.nextInt();
        System.out.println("Enter Second Number");
          int y = ag.nextInt();
        System.out.println("Enter Third Number:");
         int z = ag.nextInt();

         int Sum = x+y+z;
        System.out.println("Sum of all three Numbers");
         System.out.println(Sum);

         // write a program to calculate CGPA using marks of three Subjects(out of 100)
        System.out.println ("Taking input from user!");
        Scanner AG = new Scanner(System.in);
        System.out.println("Enter marks of subject 1:");
        int A = AG.nextInt();
        System.out.println("Enter marks of subject 2:");
        int L = AG.nextInt();
        System.out.println("Enter marks of subject 3:");
        int G = AG.nextInt();
        int total = A+L+G;
        System.out.println(total);
        double CGPA = total/30.0;
        System.out.println("Total CGPA: "+CGPA);

        //Write a java program which asks the user to enter his/her name and greets them with "Hello<name>,have a good day"text

        System.out.println ("Taking input from user!");
        Scanner ALG = new Scanner(System.in);
        System.out.println("Enter Your Name:");
        String name = ALG.nextLine();
        System.out.println("Hello "+name+", Have a good day...");

        //Write a java program to convert kilometers to miles
        System.out.println ("Taking input from user!");
        Scanner adii = new Scanner(System.in);
        System.out.println("Enter Kilometers:");
        double km = adii.nextDouble();
        double miles = km*0.62138;
        System.out.println("Miles:"+miles);

        //WRITE A JAVA PROGRAM TO DETECT WHETHER A NUMBER ENTERED BY THE USER IS INTEGER OR NOT
        System.out.println ("Taking input from user!");
        Scanner adig= new Scanner(System.in);
        System.out.println("Enter number:");
        System.out.println(adig.hasNextInt());

// q1
       










    }
}
