package chapter05.Listings;

import java.util.Scanner;

public class Listing05_11_Dec2Hex {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a decimal value: ");
        int decimal = input.nextInt();

        String hex = "";

        while (decimal != 0) {
            char hexDigit;
            int hexValue = decimal % 16;

            if (0 <= hexValue && hexValue <= 9)
                hexDigit = (char) (hexValue + '0');
            else
                hexDigit = (char) (hexValue - 10 + 'A');

            hex = hexDigit + hex;

            decimal = decimal / 16;
        }
        System.out.println("The hex value "+hex);
    }
}
