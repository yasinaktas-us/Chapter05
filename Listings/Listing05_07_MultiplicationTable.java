package chapter05.Listings;

public class Listing05_07_MultiplicationTable {
    public static void main(String[] args) {
        System.out.println("\t\t\tMultiplication Table");

        System.out.print("\t\t");
        for (int i = 1; i < 10; i++) {   // for numbers on title
            System.out.print(i + "\t");
        }
        System.out.println("\n-------------------------------------");

        for (int a = 1; a < 10; a++) {

            System.out.print(a+"\t"+"|"+"\t");     // for numbers on body
            for(int b=1;b<10;b++){
                System.out.print(a*b+"\t");
            }

            System.out.print("\n");
        }
    }
}
