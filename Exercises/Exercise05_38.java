package chapter05.Exercises;

import java.util.Scanner;

public class Exercise05_38 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter a decimal value");
        int number = input.nextInt();

        String octal = "";
        int digit = 0 ;

        while (number>=1){
            digit = number%8;

            octal = digit+ octal;

            number/=8;

        }

        System.out.println("The octal value is : "+octal);
    }
}
