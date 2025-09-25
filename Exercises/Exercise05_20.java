package chapter05.Exercises;

public class Exercise05_20 {
    public static void main(String[] args) {
        System.out.println("\t\tPrime Numbers");

        int divisor = 2;
        int count = 0;



        for (int number = 2; number < 10; number++) {
            boolean isPrime = true;
            for (divisor = 2; divisor <= number; divisor++) {

                if (number % divisor == 0 && number!=divisor) {
                    isPrime = false;
                    break;
                }}
                if (isPrime) {
                    count++;
                    System.out.print(number + " ");
                    if (count % 8 == 0)
                        System.out.println(number + " ");

                    break;
                }
            }
        }
    }

