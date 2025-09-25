package chapter05.Exercises;

public class Exercise05_33 {
    public static void main(String[] args) {


        System.out.println("Perfect numbers less than 10_000");

        for (int number = 1; number < 10000; number++) {
            int sum=0;
            for (int div = 1; div < number; div++) {
                if (number%div==0) {
                    sum+=div;
                }
            }
            if (sum==number)
                System.out.print(number+"\t\n");

        }
    }
}
