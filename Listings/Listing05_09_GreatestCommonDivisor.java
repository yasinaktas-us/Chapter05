package chapter05.Listings;

import java.util.Scanner;

public class Listing05_09_GreatestCommonDivisor {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter first integer: ");
        int number1 = input.nextInt();

        System.out.print("Enter second integer: ");
        int number2 = input.nextInt();

        int gcd = 1;
        int div = 2;
        while (div <= number1 && div <= number2) {
            if (number1 % div == 0 && number2 % div == 0){
                gcd=div;

            }
            div++;
        }
        System.out.print("The greatest common divisor for "+number1+" and "+number2+" is "+gcd);
    }
}
