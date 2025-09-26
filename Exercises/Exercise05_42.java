package chapter05.Exercises;

import java.util.Scanner;

public class Exercise05_42 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter your goal commission: ");
        double goalAmount=input.nextDouble();

        double commissionAmount=0;
        double sales=0.01;

        for (double earn = 0; earn <=30000 ; ) {
            if(0.01<=sales && sales<=5000)
                commissionAmount=sales*0.08;
            if(5000.01<=sales && sales<=10000)
                commissionAmount=((5000)*0.08)+((sales-5000)*0.10);
            if(10000.01<=sales)
                commissionAmount=((5000)*0.08)+((5000)*0.10)+(sales-10000)*0.12;
            earn=+commissionAmount;
            sales++;

        }

        System.out.println("The minimum sales \n" +
                "you have to generate in order to make $30,000: "+sales);
    }

}
