package chapter05.Exercises;

import java.util.Scanner;

public class Exercise05_22 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Loan Amount: ");
        double amount = input.nextDouble();

        System.out.print("Number of Years: ");
        int year = input.nextInt();

        System.out.print("Annual Interest Rate: ");
        double annualRate = input.nextDouble();

        //Calculated Payments
        double monthlyRate = annualRate / 1200;
        double monthlyPayment = (amount * monthlyRate) /
                (1 - (1 / (Math.pow((1 + monthlyRate), year * 12))));
        double totalPayment = monthlyPayment * 12 * year;

        System.out.println("\nMonthly Payment: " + (int) (monthlyPayment * 100) / 100.00);
        System.out.println("Total Payment: " + (int) (totalPayment * 100) / 100.00 + "\n");


        //table header
        System.out.print("#Payment\t");
        System.out.print("Interest\t");
        System.out.print("Principal\t");
        System.out.println("Balance");


        for (int month = 1; month <= year * 12; month++) {
            double interest = monthlyRate * amount;
            double principal = monthlyPayment - interest;
            amount = amount - principal;

            System.out.println(month + "\t\t\t" + (int) (interest * 100) / 100.00 + "\t\t" +
                    (int) (principal * 100) / 100.00 + "\t\t" + (int) (amount * 100) / 100.00);

        }

    }
}
