//32. Create a program to find the Least Common Multiple (LCM) of two numbers

import java.util.Scanner;

class GetInput {
    Scanner sc = new Scanner(System.in);

    int getInput() {
        return sc.nextInt();
    }
}

class LCM {
    int result1 , max ;
    LCM (int a , int b){
        max = (a>b)? a :b;
        while (true) { 
            if (max % a ==0 && max % b ==0){
                result1 = max;
                break;
            }
            max++;
        }
    }
    void output(){
        System.out.println("the LCM of given number is  :- " + result1);
    }
}


public class Question32 {
       public static void main(String[] args) {
        GetInput gi = new GetInput();

        int a = gi.getInput();
        int b = gi.getInput();

        LCM lcm = new LCM(a,b);
        lcm.output();
    }
    
}
