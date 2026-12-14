//public class Day_5 {
   //static void main() {
//        byte x = 5;
//        int k = 6;
//        short z = 8;
//        int b = 45+5;
//        float a = x+k+z+6;
//        System.out.println(a+b);
//        //Increment and Decrement operators
//      int i = 75;
//      int c = ++i;
//      System.out.println(i++);
//      System.out.println(i);
//      System.out.println(++i);
//      System.out.println(i);
//       int y = 7;
//      System.out.println(++y*8);
//      char AG = 'A';
//      System.out.println(++AG);


//}
  //      }

import java.util.Scanner;
public static void main (String[] args){

    Scanner scan = new Scanner(System.in);
    System.out.println("Enter marks of First Subject: ");
    int First = scan.nextInt();
    System.out.println("Enter marks of Second Subject: ");
    int Second = scan.nextInt();
    System.out.println("Enter marks of Third Subject: ");
    int Third = scan.nextInt();
    System.out.println("Enter marks of Fourth Subject: ");
    int Fourth = scan.nextInt();
    System.out.println("Enter marks of Fifth Subject: ");
    int Fifth = scan.nextInt();

    float percentage = ((First+Second+Third+Fourth+Fifth)/500.0f)*100;
    System.out.println("percentage:");
    System.out.println(percentage);
}