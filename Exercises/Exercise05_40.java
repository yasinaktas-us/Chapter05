package chapter05.Exercises;

public class Exercise05_40 {
    public static void main(String[] args) {

        int heads = 0;
        int tails = 0;

        for (int i = 0; i < 1_000_000; i++) {
            int coin = (int)(Math.random()*2);
            if (coin==0)
                heads++;
            else
                tails++;
        }

        System.out.println("Heads: "+heads);
        System.out.println("Tails: "+tails);
    }
}
