package chapter05.Listings;


import java.util.Scanner;

public class Listing05_04_SubtractionQuizLoop {
    public static void main(String[] args) {
        final int NUMBER_OF_QUESTIONS = 5;
        int count = 0;
        long startTime = System.currentTimeMillis();

        Scanner input = new Scanner(System.in);

        int correct = 0;
        String output = "";


        int number1 = 0;
        int number2 = 0;
        // while

        while (count < NUMBER_OF_QUESTIONS) {

            number1 = (int)(Math.random()*10);
            number2 = (int)(Math.random()*10);


            if (number1 < number2) {
                int temp = number1;
                number1 = number2;
                number2 = temp;
            }
                System.out.print("What is " + number1 + " - " + number2 + " ? ");
                int answer = input.nextInt();

                if (answer == number1 - number2) {
                    System.out.println("You are correct!!");
                    correct++;
                } else {
                    System.out.println("Wrong answer :/ \n" +
                            number1 + " - " + number2 + " is " + (number1 - number2));
                }
                count++;

                output += number1 + " - " + number2 + " = " + answer +
                        ((answer == number1 - number2) ? " Correct" : " Wrong") + "\n";


        }
            //output
            long endTime = System.currentTimeMillis();
            long testTime = endTime - startTime;

            System.out.println("\n\nCorrect count is " + correct + "\n" +
                    "Test time is " + testTime/1000 + "\n\n" +
                    output);

    }
}
