package chapter05.Exercises;

public class Exercise05_39 {
    public static void main(String[] args) {

        double commissionAmount=0;
        double sales=0.01;
        double earn=0;

        do {
            if(0.01<=sales && sales<=5000)
                commissionAmount=sales*0.08;
            if(5000.01<=sales && sales<=10000)
                commissionAmount=((5000)*0.08)+((sales-5000)*0.10);
            if(10000.01<=sales)
                commissionAmount=((5000)*0.08)+((5000)*0.10)+(sales-10000)*0.12;
            earn=+commissionAmount;
            sales++;
        }while (earn<=30000);

        System.out.println("The minimum sales \n" +
                "you have to generate in order to make $30,000: "+sales);
    }

}
