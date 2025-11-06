import java.util.Scanner;

public class FactorialCalculator {
    public static void main(String args[]){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int number = scanner.nextInt();
        int fact = calculateFactorial(number);
        System.out.println(number + "'s factorial is: " + fact);

    }
    public static int calculateFactorial(int n){
        if(n < 0){
            System.out.println("Invalid input. Factorial cannot be negative.");
        }
        int fact = 1;
        for(int i = 1; i <= n; i++){
            fact *= i;
        }
        return fact;
    }
}
