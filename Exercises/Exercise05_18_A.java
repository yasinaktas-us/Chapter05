package chapter05.Exercises;

public class Exercise05_18_A {
    public static void main(String[] args) {
        System.out.println("Pattern A");

        for (int i = 1; i <= 6; i++) {
            for (int j = 1; j <=i ; j++) {
                System.out.print(j+"\t");
            }
            System.out.println();
        }
    }
}
