package chapter05.Listings;

import java.util.Scanner;

public class Listing05_03_GuessNumber {
    public static void main(String[] args) {
        int number = (int) (Math.random() * 101);

        Scanner input = new Scanner(System.in);
        System.out.print("Guess a magic number between 0 and 100 \n");

        int guess = -1;

        while (guess != number) {
            System.out.print("Enter a guess: ");
            guess = input.nextInt();
            if (guess == number)
                System.out.println("Yes!! You got it!!!");
            if (guess < number)
                System.out.println("Your guess too low!");
            else if (guess > number)
                System.out.println("Your guess too high!");

        }
    }
}
