//import java.util.Scanner;
//import java.util.Random;
//
//public class Day_16 {
//    public static void main(String[] args) {
//
//        Scanner sc = new Scanner(System.in);
//        Random random = new Random();
//
//        System.out.println("Rock Paper Scissors Game");
//        System.out.println("0 = Rock");
//        System.out.println("1 = Paper");
//        System.out.println("2 = Scissors");
//
//        System.out.print("Enter your choice: ");
//        int user = sc.nextInt();
//
//        if (user < 0 || user > 2) {
//            System.out.println("Invalid choice!");
//            return;
//        }
//
//        int computer = random.nextInt(3);
//
//        String[] choices = {"Rock", "Paper", "Scissors"};
//
//        System.out.println("Your choice: " + choices[user]);
//        System.out.println("Computer choice: " + choices[computer]);
//
//        if (user == computer) {
//            System.out.println("It's a Draw!");
//        }
//        else if ((user == 0 && computer == 2) ||
//                (user == 1 && computer == 0) ||
//                (user == 2 && computer == 1)) {
//
//            System.out.println("Congratulations! You Win!");
//        }
//        else {
//            System.out.println("Computer Wins!");
//        }
//
//        sc.close();
//    }
//}