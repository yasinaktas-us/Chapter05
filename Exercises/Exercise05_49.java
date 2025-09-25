package chapter05.Exercises;

import java.util.Scanner;

public class Exercise05_49 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = input.nextLine().toLowerCase();
        char letter;
        int countVowel = 0;
        int countConsonants = 0;

        for (int i = 0; i <= str.length() - 1; i++) {
            letter = str.charAt(i);
            if (letter == 'a' || letter == 'e' || letter == 'i' || letter == 'o' || letter == 'u') {
                countVowel++;
            } else if (letter == ' ') {
                //spaces (' ') are replaced
            } else
                countConsonants++;
        }
        System.out.println("The number of vowels is "+countVowel);
        System.out.println("The number of consonants is "+countConsonants);
    }
}
