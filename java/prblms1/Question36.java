// 36. Create a program to print the Fibonacci series up to a certain number.

import java.util.*;

class GetInput {
    Scanner sc = new Scanner(System.in);
    int getInput(){
        return sc.nextInt();
    }
}


class Display {
    void display(int n){
        System.out.println("Fibonacci series up to " + n + " terms:");
        int a = 0, b = 1;
        for(int i = 0; i < n; i++){
            System.out.print(a + " ");
            int temp = a + b;
            a = b;
            b = temp;
        }
        System.out.println();
    }
}

public class Question36 {
    public static void main(String[] args) {
        GetInput input = new GetInput();
        System.out.print("Enter the number of terms for Fibonacci series: ");
        int num = input.getInput();
        
        Display d = new Display();
        d.display(num);
    }
}
