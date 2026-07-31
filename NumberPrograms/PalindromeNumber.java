import java.util.*;
class PalindromeNumber{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int pn =  n;
        int reverse = 0;
        while(n!=0){
            int digit = n % 10;
            reverse = reverse * 10 + digit ;
            n = n /  10; 
        }
        if(reverse == pn){
            System.out.println("Palindrome Number");
        }
        else{
            System.out.println("Not a Palindrome Number");
        }
    }
}