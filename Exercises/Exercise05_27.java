package chapter05.Exercises;

public class Exercise05_27 {
    public static void main(String[] args) {

        int count = 0;       //line control

        for (int i = 101; i <= 2100; i++) {
            if (i % 4 == 0 && i % 100 != 0 || i % 400 == 0) {
                count++;
                if (count%10==0) {
                    System.out.printf("%5d",i);
                    System.out.println();
                }else
                    System.out.printf("%5d",i);

            }
        }

    }
}
