package chapter05.Listings;

import java.util.Scanner;

public class Listing05_14_Palindrome {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = input.nextLine();

        int first = 0;                  //first index in string
        int last = str.length() - 1;      //last index in string

        boolean isPalindrome = true;        // if we find inequality,
                                            //change the situation to exit the loop

        while (first < last) {
            if (str.charAt(first) != str.charAt(last)) {
                isPalindrome = false;
                break;
            }
            first++;
            last--;
        }
        if (isPalindrome)
            System.out.println(str+" is a palindrome");
        else
            System.out.println(str+" is not a palindrome");
    }
}
