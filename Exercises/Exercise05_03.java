package chapter05.Exercises;

import java.util.Scanner;

public class Exercise05_03 {
    public static void main(String[] args) {
        final double KILOGRAM_TO_POUNDS = 2.2;
        Scanner input = new Scanner(System.in);

        //Number of rows to be shown
        System.out.print("How long do you want to view the table? ");
        int request = input.nextInt();

        //Columns names
        System.out.println("Kilograms\t\tPounds");

        //loop
        for (int i = 1; i < request; i+=2) {
            System.out.println(i+"\t\t\t\t"+(int)(i*KILOGRAM_TO_POUNDS*100)/100.00);
        }

    }
}
