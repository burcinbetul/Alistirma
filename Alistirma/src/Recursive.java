import java.util.Scanner;
public class Recursive {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = scanner.nextInt();
        int fact = calculateFactorial(number);

        if (fact != -1) {
            System.out.println(number + "'s factorial is: " + fact);
        }
    }

        // Recursive method
     public static int calculateFactorial(int n) {
        if (n < 0) {
            System.out.println("Invalid input. Factorial cannot be negative.");
            return -1;
            }
        else if (n == 0 || n == 1) {
            return 1;  // base case
            }
        else {
            return n * calculateFactorial(n - 1);  // recursive step
            }
        }
    }

