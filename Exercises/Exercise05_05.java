package chapter05.Exercises;

import java.util.Scanner;

public class Exercise05_05 {
    public static void main(String[] args) {
        final double KILOGRAM_TO_POUNDS = 2.2;

        Scanner input = new Scanner(System.in);

        //Number of rows to be shown
        System.out.print("How long do you want to view the table? ");
        int request = input.nextInt();

        //Columns names
        System.out.print("Kilograms\t\tPounds");
        System.out.print("\t | \t");
        System.out.println("Pounds\t\tKilograms");

        //loop
        for (int i = 1; i <= request; i++) {
            System.out.println(i+"\t\t\t\t"+(int)(i*KILOGRAM_TO_POUNDS*100)/100.00+"\t\t | \t"+i+"\t\t\t"+(i/KILOGRAM_TO_POUNDS*100)/100.00);

        }

    }
}
