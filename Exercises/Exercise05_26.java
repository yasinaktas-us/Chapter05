package chapter05.Exercises;

public class Exercise05_26 {
    public static void main(String[] args) {

        double e=1;               //Euler's number

        for (int i = 1; i <= 10000; i++) {
            //for factorial in divisor
            double factorial=1;       // 0! is 1
            for (int j = 1; j <= i; j++) {
                factorial*=j;
            }
            e+=(1/factorial);
        }
        System.out.println("e for i=10000 is : "+e);

    }
}
