package chapter05.Exercises;

import java.util.Random;
import java.util.Scanner;

public class Exercise05_34 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int countDraw = 0;
        int countUser = 0;
        int countComputer = 0;

        boolean isContinue=true;
        while (isContinue) {
            Random random = new Random();
            int computer = random.nextInt(2);
            System.out.println("Enter your choose: \n" +
                    "scissor (0), rock (1), paper (2)");
            int choose = input.nextInt();
            switch (computer) {
                case 0:
                    System.out.print("The computer is scissor. ");
                    break;
                case 1:
                    System.out.print("The computer is rock. ");
                    break;
                case 2:
                    System.out.print("The computer is paper. ");
                    break;
            }
            switch (choose) {
                case 0:
                    System.out.print("You are scissor ");
                    break;
                case 1:
                    System.out.print("You are rock ");
                    break;
                case 2:
                    System.out.print("You are paper ");
                    break;
            }
            if (computer == 0) {
                if (choose == 0) {
                    System.out.println("too. It is a draw.");
                } else if (choose == 1) {
                    System.out.println("You won.");
                    countUser++;
                } else {
                    System.out.println("you lose.");
                    countComputer++;
                }
            } else if (computer == 1) {
                if (choose == 0) {
                    System.out.println("You lose.");
                    countComputer++;
                } else if (choose == 1) {
                    System.out.println("too. It is a draw.");
                } else {
                    System.out.println("You win.");
                    countUser++;
                }
            } else {
                if (choose == 0) {
                    System.out.println("You win.");
                    countUser++;
                } else if (choose == 1) {
                    System.out.println("You lose.");
                    countComputer++;
                } else {
                    System.out.println("too. It is a draw.");
                }
            }
            if((countUser!=0 && countComputer!=0)&&
                    ((countUser>=2*countComputer)||
                    (countComputer>=2*countUser)))
                isContinue=false;
        }
        System.out.println("You:" +countUser);
        System.out.println("Computer :" +countComputer);
        if(countComputer>countUser)
            System.out.println("You lose.");
        else
            System.out.println("You win.");

    }


}
