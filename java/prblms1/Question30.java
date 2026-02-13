//30. Write a function that calculates the factorial of a given number.
import java.util.Scanner;

public class Question30 {
    public static void main(String[] args) {
        System.out.print("enter the value to find the factorial :- ");
        Scanner s = new Scanner(System.in);
        long n = s.nextLong();
        
        long fact = 1 ;
        for( int i = 1 ; i <= n ; i++)
        {
           fact = fact * i ;
        }
        System.out.println("Factorial of the number " + n + " is := " + fact);
    
    }
    
}
