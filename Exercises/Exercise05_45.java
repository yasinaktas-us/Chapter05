package chapter05.Exercises;

import java.util.Scanner;

public class Exercise05_45 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter ten numbers: ");

        double number;
        double sum=0;
        double sum2=0;

        for (int i = 1; i <= 10; i++) {
            number=input.nextDouble();
            sum+=number;
            sum2+=(number*number);
        }
        double mean = sum/10;
        double deviation=Math.sqrt(((sum2)-((sum*sum)/10))/9);

        System.out.println("The mean is: "+mean);
        System.out.print("The standard deviation is: "+deviation);
    }
}
