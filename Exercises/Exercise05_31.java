package chapter05.Exercises;

import java.util.Scanner;

public class Exercise05_31 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the initial deposit amount: ");
        double amount = input.nextDouble();

        System.out.print("Enter annual percentage yield: ");
        double rate = input.nextDouble();

        System.out.print("Enter maturity period (number of months): ");
        int month = input.nextInt();

        // table header
        System.out.println("Month\t\tCD Value");

        for (int i = 1; i <= month; i++) {
            amount = amount + (amount * rate / 1200);
            System.out.println(i + "\t\t\t" + (int)(amount*100)/100.00);
        }
    }
}
