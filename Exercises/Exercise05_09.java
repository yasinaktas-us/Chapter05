package chapter05.Exercises;

import java.util.Scanner;

public class Exercise05_09 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String firstStudent = "";
        int firstScore = 0;

        String secondStudent = "";
        int secondScore = 0;

        System.out.print("Enter the number of students: ");
        int totalStudent = input.nextInt();

        int studentNumber = 1;
        while (studentNumber <= totalStudent) {
            System.out.println("Enter the " + studentNumber + ". student's name: ");
            String studentName = input.next();
            System.out.println("Enter the " + studentNumber + ". student's score: ");
            int score = input.nextInt();

            if(score>firstScore){
                firstStudent=studentName;
                firstScore=score;
            } else if (score>secondScore) {
                secondStudent=studentName;
                secondScore=score;
            }
            studentNumber++;
        }
        System.out.println("First student of the class: " + firstStudent + "\n" +
                "Highest score:" + firstScore);
        System.out.println("Second student of the class: " + secondStudent + "\n" +
                "Second score:" + secondScore);
    }
}
