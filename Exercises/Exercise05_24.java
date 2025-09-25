package chapter05.Exercises;

public class Exercise05_24 {
    public static void main(String[] args) {

        double sum = 0;
        for (double i = 1; i < 100; i=i+2) {
            sum+=i/(i+2);
        }
        System.out.println(sum);
    }
}
