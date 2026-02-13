//29. Create a program to sum all odd numbers from 1 to a specified number N.
import java.util.*;

public class Question29 {
    public static void main(String[] args) {
        System.out.println("sum of all add number from 1 to N");
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the value of N :- ");
        int N = sc.nextInt();
        int sum = 0;
        for (int i = 1; i <= N; i += 2){
            sum =sum + i;
        }
        System.out.println("sum of the the odd number from 1 to n is :- " + sum);
        sc.close();
    }
    
}
