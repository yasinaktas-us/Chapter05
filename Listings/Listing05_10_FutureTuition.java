package chapter05.Listings;

public class Listing05_10_FutureTuition {
    public static void main(String[] args) {
        double tuition =10000;
        int year=0;

        while(tuition<20000) {
            tuition = tuition * 1.07;
            year++;
        }
        System.out.print("Tuition will be doubled in "+year+" years. " +
                "Total amount will be $"+(int)(tuition*100)/100.0);
    }
}
