package chapter05.Exercises;

import java.util.Scanner;

public class Exercise05_21 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Loan Amount: ");
        double amount = input.nextDouble();

        System.out.print("Number of Years: ");
        int year = input.nextInt();

        //table header
        System.out.print("Interest Year\t\t");
        System.out.print("Monthly Payment\t\t");
        System.out.println("Total Payment");

        for (double rate = 5.0; rate <= 8.0; rate = rate + 0.125) {

            double monthlyRate = rate / 1200;
            double monthlyPayment = (amount * monthlyRate) /
                    (1 - (1 / (Math.pow((1 + monthlyRate), year * 12))));
            double totalPayment = monthlyPayment * 12 * year;

            System.out.printf("%.3f",+rate);
            System.out.print("%"+"\t\t\t\t");

            System.out.print((int)(monthlyPayment*100)/100.00+"\t\t\t\t");

            System.out.println((int)(totalPayment*100)/100.00);



        }
    }
}
