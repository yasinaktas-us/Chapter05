package chapter05.Exercises;

import java.util.Scanner;

public class Exercise05_51 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the first string: ");
        String strFirst = input.nextLine();

        System.out.print("Enter the second string: ");
        String strSecond = input.nextLine();

        String refer = "";
        String prefix ="";
        if (strFirst.length() < strSecond.length())
            refer = strFirst;
        else
            refer = strSecond;

        for (int i = 0; i <= refer.length()-1; i++) {
            if(strFirst.charAt(i)==strSecond.charAt(i))
                prefix+=strFirst.charAt(i);
        }
        System.out.print("The common prefix is "+prefix);
    }

}
