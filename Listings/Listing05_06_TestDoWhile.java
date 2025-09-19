package chapter05.Listings;

import java.util.Scanner;

public class Listing05_06_TestDoWhile {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int sum = 0;
        int data;
        do {
            System.out.print("Enter an integer \n(Enter '0' for exit and shows total): ");
            data = input.nextInt();
            sum += data;
        }    while (data !=0) ;

        System.out.println("Total is " +sum);
    }
}
