package chapter05.Exercises;

import java.util.Scanner;

public class Exercise05_01 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int negativeCount=0;
        int positiveCount=0;
        double sum=0;
        System.out.println("Enter integers, the input ends if it is 0: ");
        int number = input.nextInt();

        if(number==0) {
            System.out.println("No numbers are entered except 0");
            System.exit(0);
        }


        while (number!=0) {
            if (number <0 ) {
                negativeCount++;
            } else if (number>0) {
                positiveCount++;
            }
            sum+=number;

            number=input.nextInt();
        }



        System.out.println("The number of positives is "+positiveCount+"\n" +
                            "The number of negatives is "+negativeCount+"\n" +
                            "The total is "+sum+"\n" +
                            "The average is "+(sum/(positiveCount+negativeCount)));
    }
}
