package chapter05.Exercises;

public class Exercise05_13 {
    public static void main(String[] args) {

        int i = 1;

        while(Math.pow(i,3)<12000){
            i++;
        }
        // if i*i*i > 12000 exit from loop,
        // we take the previous value of "i"

        System.out.println("The largest n such that n3<12,000 is: \n" +
                (i-1));
    }
}
