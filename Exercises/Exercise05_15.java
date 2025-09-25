package chapter05.Exercises;

public class Exercise05_15 {
    public static void main(String[] args) {


        System.out.println("\t\tSimple ASCII Table");
        //char to int for ASCII value
        int first = '!';
        int last = '~';

        //counter for line following
        int count = 0;

        //loop for display

        for (int start = first; start <= last; start++) {
            count++;
            //ten characters per line
            if (count % 10 == 0)
                System.out.println((char) start);
            else
                System.out.print((char) start + "\t");

        }
    }
}
