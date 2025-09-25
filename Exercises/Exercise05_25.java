package chapter05.Exercises;

public class Exercise05_25 {
    public static void main(String[] args) {

        double sum = 0;

        for (int i=1;i<=10000;i++){
            sum+=(Math.pow((-1),(i+1)))/(2*i-1);
        }
        double pi = 4*sum;
        System.out.println("Pi for i=10000 : "+pi);


        double sum5 = 0;

        for (int i=1;i<=50000;i++){
            sum5+=(Math.pow((-1),(i+1)))/(2*i-1);
        }
        pi = 4*sum5;
        System.out.println("Pi for i=50000 : "+pi);
        double sum10 = 0;

        for (int i=1;i<=100000;i++){
            sum10+=(Math.pow((-1),(i+1)))/(2*i-1);
        }
        pi = 4*sum10;
        System.out.println("Pi for i=100000 : "+pi);
    }


}
