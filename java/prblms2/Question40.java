//  Create a program to find the sum and average of all elements in an array.

import java.util.*;

class GetInput {
    Scanner s = new Scanner(System.in);

    int getInput(){
        return s.nextInt();
    }
}

public class Question40 {
    public static void main(String[] args) {
        System.out.println("hey, this is 40th question of the java .");
        System.out.println("basically the question is to find the the sum of all the element of an array");
        System.out.print("so kindly give me the the no of element u want to add in the array (plzz give between 1 to 100) :- ");

        GetInput input = new GetInput();
        int n = input.getInput();
        
        System.out.print(" u give the no of element :- " + n);
        int[] arr = new int[n];
        
        System.out.print("\n give the numbers of the array :- ");

        for(int i = 0; i<n ; i++){
            arr[i]=input.getInput();
        }

        System.out.println("thanku for giving me the input. ");
        System.out.println("your given array is as follow");

        for(int i = 0; i < n ; i++){
            System.out.println(arr[i]);
        }

        // Sum s = new Sum();
        int result = 0;

        for (int j = 0 ; j< n ; j++){
            result = result + arr[j] ;
        }

        System.out.println("ur process is complet ur sum is :- " + result);
    }
}

