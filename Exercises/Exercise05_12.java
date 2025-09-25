package chapter05.Exercises;

public class Exercise05_12 {
    public static void main(String[] args) {

        int i = 1;

        while(Math.pow(i,2)<12000){
            i++;
        }
        //if i*i > 12000 exit from while loop and tell that number
        System.out.println("The smallest n such that n2>12,000 is: \n" +
                ""+i);
    }
}
