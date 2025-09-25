package chapter05.Exercises;

import java.util.Scanner;

public class Exercise05_32 {
    public static void main(String[] args) {


        Scanner input = new Scanner(System.in);
        System.out.println("Enter your lucky number (two digits): ");
        int guess = input.nextInt();


        int winDigit1 = (int) (Math.random() * 10);
        int winDigit2 = (int) (Math.random() * 10);

        while (winDigit1==winDigit2){
            winDigit2=(int) (Math.random() * 10);
        }


        int guessDigit1 = guess % 10;
        int guessDigit2 = guess / 10;


        if (guessDigit1 == winDigit1 && guessDigit2 == winDigit2) {
            System.out.println("JACKPOT!!! You win $10000!!!");

        } else if ((winDigit1 == guessDigit2) && (winDigit2 == guessDigit1)) {
            System.out.println("Congrats!! You win $3000!!");

        } else if ((winDigit1 == guessDigit1) ||
                (winDigit1 == guessDigit2) ||
                (winDigit2 == guessDigit1) ||
                (winDigit2 == guessDigit2)) {
            System.out.println("Congrats!! You win $1000!!");

        } else
            System.out.println("Sorry :((");
    }


}

