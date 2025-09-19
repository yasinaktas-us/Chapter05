package chapter05.Listings;

import java.util.Scanner;

public class Listing05_02_GuessNumberOneTime {
    public static void main(String[] args) {

        int number = (int) (Math.random() * 101);

        Scanner input = new Scanner(System.in);
        System.out.println("Guess a magic number between 0 and 100: ");


        int guess = 0;

        while (guess != number) {
            System.out.print("Enter your guess: ");
            guess = input.nextInt();


            if (guess == number)
                System.out.println("YES, the number is " + number);
            else if (guess > number) {
                System.out.println("Your guess is too high!");
            } else
                System.out.println("Your guess is too low");
        }
    }
}
