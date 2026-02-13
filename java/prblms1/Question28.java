// Question :-  Develop a program that prints the multiplication table for a given number.

import java.util.*;

public class Question28 {
    public static void main(String[] args) {
        System.out.print("Enter the number :- ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 1; i <= 10; i++) {
            int result = n * i;
            System.out.println(n + " * " + i + " = " + result);
        }
        sc.close();
    }
}