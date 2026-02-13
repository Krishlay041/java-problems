//31. Create a program that computes the sum of the digits of an integer.
import java.util.Scanner;

public class Question31 {
    public static void main(String[] args) {
        System.out.print("enter the number to find the sum of ditits :-");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum =0;
        while(n>0){
           int digit = n % 10 ;
           sum = sum + digit ;
           n = n / 10 ;
        }
        System.out.println("Sum of digit is :- " + sum);
    }
    
}
