package chapter05.Exercises;

public class Exercise05_07 {
    public static void main(String[] args) {
        double tuition = 10000;
        double cost =0;

        //Tuition of the future 10 years
        for (int i = 1; i <=10; i++) {
            tuition = tuition*1.05;
        }
        System.out.println("Tuition on after 10 year: $"+(int)(tuition*100)/100.00);

        //total cost of four years' of tuition after the ten years
        for (int year=1; year<=4; year++){
            tuition *=1.05;
            cost += tuition;
        }
        System.out.println("Total cost of four years: $"+(int)(cost*100)/100.00);
    }
}
