package chapter05.Exercises;

import java.util.Scanner;

public class Exercise05_41 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);


        System.out.print("Enter numbers: ");
        int number = input.nextInt();
        int largest = number;
        int count = 1;   //All entered numbers exist at least once

        while (number != 0) {
            number = input.nextInt();
            if (number==largest)
                count++;
            if (number > largest) {
                largest = number;

            }
        }
        System.out.print("The largest number "+largest+"\n" +
                        "The occurrence count of the largest is a " + count);

    }
}
