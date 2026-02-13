// 35. Create a program to reverse the digits of a number.

import java.util.*;

class GetInput {
    Scanner sc = new Scanner(System.in);
    int getInput(){
        return sc.nextInt();
    }
}

class Reverse {
    int result;
    Reverse (int a){
        int rev = 0;
        while(a != 0){
            int rem = a % 10;
            rev = rev * 10 + rem;
            a = a / 10;
        }
        result = rev;
    }
}

class Display {
    void display(int result){
        System.out.print(" the reversed number is :- " + result);
    }
}

public class Question35 {
    public static void main(String[] args) {
        GetInput input = new GetInput();
        System.out.print(" Enter the number to reverse :- ");
        int num = input.getInput();
        Reverse r = new Reverse(num);
        Display d = new Display();
        d.display(r.result);
    } 
}
