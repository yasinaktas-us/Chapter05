package chapter05.Exercises;

import java.util.Scanner;

public class Exercise05_47 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the first 12 digits of an ISBN-13 as a string: ");

        // preventing the input of a string of the program
        long isbnNumber=input.nextLong();
        String isbn =""+isbnNumber;


        if(isbn.length()!=12) {
            System.out.print(isbn + " is an invalid input");
            System.exit(0);
        }
        long digit=0;
        long remaining=0;
        int sum =0;

        for (int i = 0; i <= isbn.length()-1; i++) {
            //first loop for d12
            //second loop for d11
            //...
            //last loop for d1
            if(i%2==0) {
                digit = isbnNumber % 10;
                sum += 3*digit;
            }
            else {
                digit = isbnNumber % 10;
                sum += digit;
            }

            remaining =isbnNumber/10;
            isbnNumber=remaining;
        }
        int lastDigit= 10-(sum%10);
        if (lastDigit==10)
            lastDigit=0;
        System.out.println("The ISBN-13 number is "+isbn+lastDigit);
    }
}
