package chapter05.Exercises;

public class Exercise05_23 {
    public static void main(String[] args) {

        //1.0 to 0.00000....

        double sum1=0;
        double first = 1.0;
        while (first<=50000){
            sum1+=1/first;
            first++;
        }
        System.out.println("1 ---> n : "+sum1);

        //0.0000 to 1

        double sum2=0;
        for (double last = 50000; last >=1 ; last--) {
            sum2+=1/last;
        }
        System.out.println("n ---> 1 : "+sum2);

    }
}
