package chapter05.Exercises;

import java.util.Scanner;

public class Exercise05_17 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a integer: ");
        int number = input.nextInt();

        int left =0;
        int right=0;

        for (int line = 1; line <= number; line++) {
            for (int tab = 1; tab <= number-line; tab++) {
                System.out.print("\t");
            }
            for (left = line; left > 1  ; left--) {
                System.out.print(left+"\t");
            }
            for (right = 1; right <= line; right++) {
                System.out.print(right+"\t");
            }
            System.out.println();
        }
    }
}
