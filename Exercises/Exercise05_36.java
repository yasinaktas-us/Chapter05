package chapter05.Exercises;

import java.util.Scanner;

public class Exercise05_36 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the first 9 digits of an ISBN : ");

        String isbn = input.nextLine();

        int sum = 0;

        for (int i = 0; i <= isbn.length()-1; i++) {
            sum+=(int)(isbn.charAt(i))*(i+1);
        }
        int isbnLast=sum%11;
        if(isbnLast==0)
            System.out.println("The ISBN-10 number is: "+isbn+"X");
        else
            System.out.println("The ISBN-10 number is: "+isbn+isbnLast);

    }
}
