package chapter05.Exercises;

import java.util.Scanner;

public class Exercise05_29 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a year: ");
        int year = input.nextInt();

        System.out.print("Enter a day: ");
        int day = input.nextInt();
        String dayName="";
        String monthName="";
        int monthDay=0;
        boolean isLeapYear=false;
        if((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0))
            isLeapYear=true;
        for (int month = 1; month <=12 ; month++) {

            //for other months
            if(month==1 || month==3||month==5||month==7||month==8||month==10||month==12)
                monthDay=31;
            else if(month==4||month==6||month==9||month==11)
                monthDay=30;

            //for February
            if(month==2&&isLeapYear==true)
                monthDay=29;
            else if (month==2&&isLeapYear==false)
                monthDay=28;


            switch (day){
                case 1: dayName="Monday";break;
                case 2: dayName="Tuesday";break;
                case 3: dayName="Wednesday";break;
                case 4: dayName="Thursday";break;
                case 5: dayName="Friday";break;
                case 6: dayName="Saturday";break;
                case 0: dayName="Sunday";break;
            }
            switch (month){
                case 1: monthName="January";break;
                case 2: monthName="February";break;
                case 3: monthName="March";break;
                case 4: monthName="April";break;
                case 5: monthName="May";break;
                case 6: monthName="June";break;
                case 7: monthName="July";break;
                case 8: monthName="August";break;
                case 9: monthName="September";break;
                case 10: monthName="October";break;
                case 11: monthName="November";break;
                case 12: monthName="December";break;
            }

            System.out.println();
            System.out.println("\t\t"+monthName+" "+year);
            System.out.println("-------------------------");
            System.out.println("Sun\tMon\tTue\tWed\tThu\tFri\tSat");

            for (int j = 1; j <= day; j++) {
                System.out.print("\t");
            }
            for (int i = 1; i <= monthDay; i++) {
                System.out.print(i+"\t");
                if((day+i)%7==0)
                    System.out.println();

            }
            System.out.println();


            day = day + (monthDay % 7);
            day = day % 7;
        }

    }

}
