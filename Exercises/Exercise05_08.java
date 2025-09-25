package chapter05.Exercises;

import java.util.Scanner;

public class Exercise05_08 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String highestStudent = "";
        int highestScore = 0;

        System.out.print("Enter the number of students: ");
        int studentNumber = input.nextInt();

        for (int i = 1; i <= studentNumber; i++) {
            System.out.println("Enter the "+i+". student's name: ");
            String student = input.next();

            System.out.println("Enter the "+i+". student's score: ");
            int score = input.nextInt();
            if (score > highestScore) {
                highestStudent = student;
                highestScore = score;
            }
        }
        System.out.println("First student of the class: " + highestStudent + "\n" +
                "Highest score:" + highestScore);
    }
}
