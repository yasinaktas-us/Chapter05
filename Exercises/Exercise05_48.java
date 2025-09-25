package chapter05.Exercises;

import java.util.Scanner;

public class Exercise05_48 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String word = input.nextLine();
        String newWord = "";

        for (int i = 0; i <= word.length()-1; i++) {
            if(i%2==0)
                newWord+=word.charAt(i);
        }
        System.out.print("New word: "+newWord);
    }
}
