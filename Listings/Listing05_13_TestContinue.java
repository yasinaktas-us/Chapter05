package chapter05.Listings;

public class Listing05_13_TestContinue {
    public static void main(String[] args) {

        int number = 0;
        int sum = 0;

        while (number < 20) {
            number++;
            if (number==10 || number%4==0)
                continue;           // ignore line 13, jump to end of "while"(line 14) (NOT EXIT from while)
            sum+=number;
        }
        System.out.print("The sum is: "+sum);
    }
}
