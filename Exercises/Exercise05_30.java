package chapter05.Exercises;

import java.util.Scanner;

public class Exercise05_30 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        //saving amount for each month
        System.out.print("Enter an amount: ");
        double amount = input.nextDouble();

        //annual rate
        System.out.print("Enter a rate: ");
        double rate = input.nextDouble();

        //month
        System.out.print("Enter a month: ");
        int month = input.nextInt();

        rate = rate / 100;      //percent
        double monthlyRate = rate / 12;

        double save = 0;        // earn money from saving

        for (int i = 1; i <= month; i++) {
            save = (amount + save) * (1 + monthlyRate);
        }
        System.out.println("amount in the savings account after the " + month + ". month: " + (int)(save*100)/100.000);

    }
}
