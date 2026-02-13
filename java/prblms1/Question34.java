// 34. Create a program to check whether a given number is prime.

import java.util.*;

class GetInput {
    Scanner sc = new Scanner(System.in);
    int getInput(){
        return sc.nextInt();
    }
}

class PrimeCheck{
    int count = 0;

    PrimeCheck( int a){
        for(int i=1 ; i<=a; i++){
            if(a % i == 0){
                count++;
            }
        }
    }
}
public class Question34 {
    public static void main(String[] args) {
        GetInput input = new GetInput();
        System.out.print("Enter the the number which u want to check prime or not :-");
        int num = input.getInput();
        PrimeCheck oc = new PrimeCheck(num);
        if (oc.count ==2){
            System.out.println("The given number is prime");
        }
        else{
            System.out.println("The goven number is not prime number");
        }
        }
}
