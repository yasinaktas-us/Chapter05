package chapter05.Listings;

public class Listing05_15PrimeNumber {
    public static void main(String[] args) {
        final int NUMBER_OF_PRIMES = 50;
        final int NUMBER_OF_PRIMES_PER_LINE = 10;
        int count = 0;       //counter of prime numbers
        int number = 2;       //first prime number

        System.out.println("The first 50 prime numbers are \n");

        while (count < NUMBER_OF_PRIMES) {

            boolean isPrime = true;

            for (int div = 2; div < number; div++)
                if (number % div == 0) {
                    isPrime = false;
                    break;
                }

            if (isPrime) {
                count++;

                if (count % NUMBER_OF_PRIMES_PER_LINE == 0)
                    System.out.println(number);          //10th number on the line
                else
                    System.out.print(number + "\t");          //10th number on the line
            }
            number++;


        }
    }
}

