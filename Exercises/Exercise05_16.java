package chapter05.Exercises;

import java.util.Scanner;

public class Exercise05_16 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = input.nextInt();

        String factors = "";

        for (int div = 2; div <= number; div++) {
            while (number % div == 0) {
                number /= div;
                factors += div + ",";
            }
        }
        factors = factors.substring(0, factors.length() - 1);       //the comma(,) in the last character was deleted
        System.out.println("The factors of this number are " + factors+".");
    }
}
