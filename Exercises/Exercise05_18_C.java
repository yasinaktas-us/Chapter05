package chapter05.Exercises;

public class Exercise05_18_C {
    public static void main(String[] args) {
        System.out.println("Pattern C");

        for (int i = 1; i <= 6; i++) {
            for (int tab = 1; tab <= 6 - i; tab++) {
                System.out.print("\t");
            }
            for (int j = i; j > 0; j--) {
                System.out.print(j+"\t");
            }
            System.out.println();
        }
    }
}
