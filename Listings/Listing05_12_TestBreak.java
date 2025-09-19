package chapter05.Listings;

public class Listing05_12_TestBreak {
    public static void main(String[] args) {
        int sum = 0;
        int number = 0;

        while (number <20) {
            sum=sum+number;
            if(sum>=100)
                break;    //exit the while loop, jump to line 14
            number ++;
        }
        System.out.print("Sum : "+sum+
                "\nNumber : "+number);
    }
}
