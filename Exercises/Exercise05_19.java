package chapter05.Exercises;

import java.util.Scanner;

public class Exercise05_19 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        //enter number for pyramid line
        System.out.print("Enter a integer: ");
        int number = input.nextInt();

        System.out.println("\t\tPyramid Pattern");

        for (int line = 1; line <= number; line++) {
            for (int tab = 1; tab <= number-line; tab++) {
                System.out.print("\t");
            }
            for (int left = 0; left < line; left++) {

                System.out.print((int)Math.pow(2,left)+"\t");
            }
            for (int right = line-2; right >= 0; right--) {

                System.out.print((int)Math.pow(2,right)+"\t");
            }
            System.out.println();
        }
    }
}
