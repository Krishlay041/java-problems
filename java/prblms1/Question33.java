import java.util.Scanner;

// Input class
class GetInput {
    Scanner sc = new Scanner(System.in);

    int getInput() {
        return sc.nextInt();
    }
}

// HCF class
class HCF {
    int result;

    HCF(int a, int b) {
        while (b != 0) {
            int rem = a % b;
            a = b;
            b = rem;
        }
        result = a;
    }
}

// Display class
class Display {
    void output(int result) {
        System.out.println("The GCD of given numbers is :- " + result);
    }
}

// Main class
public class Question33 {
    public static void main(String[] args) {

        GetInput input = new GetInput();

        System.out.print("Enter the 1st number: ");
        int num1 = input.getInput();

        System.out.print("Enter the 2nd number: ");
        int num2 = input.getInput();

        HCF hcf = new HCF(num1, num2);

        Display d = new Display();
        d.output(hcf.result);
    }
}
