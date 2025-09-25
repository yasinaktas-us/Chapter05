package chapter05.Exercises;

import java.util.Scanner;

public class Exercise05_14 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int divisor=1;

        System.out.print("Enter number 1: ");
        int number1= input.nextInt();

        System.out.print("Enter number 2: ");
        int number2= input.nextInt();

        if(number1<number2)
            divisor = number1;
        else if (number2<number1) {
            divisor=number2;
        }else
            System.out.println("The numbers are equals");

        while (number1%divisor!=0 || number2%divisor!=0){
            divisor--;
        }
        System.out.println("The greatest common divisor for "+number1+" and "+number2+" is : "+divisor);
    }
}
