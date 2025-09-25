package chapter05.Exercises;

import java.util.Scanner;

public class Exercise05_04 {
    public static void main(String[] args) {
        final double MILES_TO_KILOMETERS = 1.609;
        Scanner input = new Scanner(System.in);

        //Number of rows to be shown
        System.out.print("How long do you want to view the table? ");
        int request = input.nextInt();

        // Columns names
        System.out.println("Miles\t\tKilometers");

        //loop
        for (int i = 1; i <= request; i++) {
            System.out.println(i+"\t\t\t"+(i*MILES_TO_KILOMETERS));
        }
    }
}
