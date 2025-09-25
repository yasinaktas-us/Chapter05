package chapter05.Exercises;

import java.util.Scanner;

public class Exercise05_02 {
    public static void main(String[] args) {
        final int NUMBER_OF_QUESTIONS = 10;
        long startTime = System.currentTimeMillis();

        int count = 0;
        int correct = 0;
        String output = "";

        int nubmer1 = 0;
        int nubmer2 = 0;

        while (count < NUMBER_OF_QUESTIONS) {
            nubmer1 = (int) (Math.random() * 15);
            nubmer2 = (int) (Math.random() * 15);

            if (nubmer1 < nubmer2) {
                int temp = nubmer2;
                nubmer2 = nubmer1;
                nubmer1 = temp;           //swap
            }

            Scanner input = new Scanner(System.in);

            System.out.print(nubmer1 + " - " + nubmer2 + " = ? ");
            int answer = input.nextInt();

            boolean isCorrect = true;
            if (answer == (nubmer1 - nubmer2)) {
                correct++;
            } else {
                isCorrect = false;
            }
            output += nubmer1 + " - " + nubmer2 + " = " + (answer) + " --> " + ((isCorrect) ? "Correct\n" : "Wrong\n");

            count++;
        }
        long endTime = System.currentTimeMillis();
        long testTime = endTime - startTime;
        output += "\n\nYour correct answers: " + correct + "\n" +
                "Your time: " + (testTime/1000);
        System.out.println(output);

    }
}
