package chapter05.Exercises;

import java.util.Scanner;

public class Exercise05_06 {
    public static void main(String[] args) {
        final double MILES_TO_KILOMETERS = 1.609;

        Scanner input = new Scanner(System.in);

        //Number of rows to be shown
        System.out.print("How long do you want to view the table? ");
        int request = input.nextInt();

        //Columns names
        System.out.print("Miles\t\t\tKilometers");
        System.out.print("\t | \t");
        System.out.println("Kilometers\t\t\tMiles");

        //loop
        for (int i = 1; i <= request; i++) {
            System.out.println(i+"\t\t\t\t"+(int)(i*MILES_TO_KILOMETERS*100)/100.00+"\t\t | \t"+i+"\t\t\t"+(i/MILES_TO_KILOMETERS*100)/100.00);

        }

    }

}
