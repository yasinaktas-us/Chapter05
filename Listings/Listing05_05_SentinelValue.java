package chapter05.Listings;

import java.util.Scanner;

public class Listing05_05_SentinelValue {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter an integer \n(the input end and it shows total if it is 0):  ");
        int data = input.nextInt();

        int sum = 0;

        while (data != 0) {
            sum = sum + data;

            System.out.print("Enter an integer \n(the input end and it shows total if it is 0):  ");
            data = input.nextInt();

        }
        System.out.println("\n The total is " + sum);

        //infinite loop -- don't use double in loops
        double item = 1; double sum1 = 0;
        while (item != 0) { // No guarantee item will be 0
            sum1 += item;
            item -= 0.1;
        }
        System.out.println(sum1);
    }
}
