package chapter05.Exercises;

public class Exercise05_11 {
    public static void main(String[] args) {
        final int NUMBERS_PER_LINE = 10;
        int count = 0;

        System.out.println("The divisible by 5 or 6 but not both numbers from 100 to 1,000\n");

        int i = 100;
        while (i <= 1000) {
            if (i % 5 == 0 ^ i % 6 == 0) {
                count++;

                if (count % NUMBERS_PER_LINE == 0) {
                    System.out.println(i);
                } else
                    System.out.print(i + "\t");
            }
            i++;
        }
    }
}

