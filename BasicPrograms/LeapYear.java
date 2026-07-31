import java.util.*;
class LeapYear{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter year to check whether it is a leap year or Not");
        int year = sc.nextInt();
        if(year % 400 ==0 || year % 4 == 0 && year % 100 != 0){
            System.out.println("It's a leap year");
        }
        else{
            System.out.println("It's Not leap Year");
        }

    }
}