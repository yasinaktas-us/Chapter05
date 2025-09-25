package chapter05.Exercises;

public class Exercise05_18_D {
    public static void main(String[] args) {
        System.out.println("Pattern D");

        for (int i = 1; i <=6 ; i++) {
            for (int tab = 1; tab < i; tab++) {
                System.out.print("\t");
            }
            for (int j = i; j <=6 ; j++) {
                System.out.print(j+"\t");
            }
            System.out.println();
        }
    }
}
