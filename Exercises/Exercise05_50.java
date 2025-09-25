package chapter05.Exercises;

import java.util.Scanner;

public class Exercise05_50 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = input.nextLine();
        char asciiCheck;
        int countUpper=0;
        for (int i = 0; i <= str.length()-1; i++) {
            asciiCheck = str.charAt(i);
            if((int)'A'<=(int)asciiCheck && (int)asciiCheck<=(int)'Z')
                countUpper++;
        }
        System.out.print(" The number of uppercase letters is "+countUpper);
    }
}
