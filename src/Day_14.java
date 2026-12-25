
import jdk.swing.interop.SwingInterOpUtils;

import java.util.Scanner;
public class Day_14 {
    static void main() {
        //QUESTION NO.1
//        int a = 10;
//        if(a==11)
//            System.out.println("I am 11");
//        else
//            System.out.println("I am not 11");

// QUESTION NO.2
        byte m1,m2,m3;
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter your marks in physics");
        m1 = sc.nextByte();
        System.out.println("Enter your marks in chemistry");
        m2= sc.nextByte();
        System.out.println("Enter your marks in mathematics");
        m3= sc.nextByte();
        float avg = (m1 +m2+m3)/3.0f;
        System.out.println("your overall percentage is: "+avg);
        if (avg>=33 && m1>=33 && m2>=33 && m3>=33) {
            System.out.println("Congratulations,you have been promoted");
        }
        else{
            System.out.println("Sorry,you have not been promoted");

        }

    }

}
