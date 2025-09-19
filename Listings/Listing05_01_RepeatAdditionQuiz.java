package chapter05.Listings;

import java.util.Scanner;

public class Listing05_01_RepeatAdditionQuiz {
    public static void main(String[] args) {
        int number1 = (int)(Math.random()*10);
        int number2 = (int)(Math.random()*10);

        Scanner input =new Scanner(System.in);

        System.out.print("What is "+ number1+" + "+number2+" ?");
        int answer = input.nextInt();

        while (answer != number1+number2) {
            System.out.println("Wrong answer!! Try again \n" +
                    "What is "+ number1+" + "+number2+" ?");
            answer = input.nextInt();
        }
        System.out.print("Correct!! You got it!");

    }
}
