package chapter05.Exercises;

import java.util.Scanner;

public class Exercise05_37 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter a decimal value");
        int number = input.nextInt();

        String binary = "";
        int digit;

        //divide by 2 until becomes '1'
        while (number >= 1) {

            if (number%2==0)
                digit=0;
            //number % 2 == 1 OR number == 1
            else
                digit=1;

            //continue by adding to it
            binary=digit+binary;
            number = number / 2;
        }
        System.out.println("The binary value: "+binary);

    }
}
