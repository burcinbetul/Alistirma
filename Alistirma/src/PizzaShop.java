import java.util.Scanner;
public class PizzaShop {
    public static void main(String args[]) {
    Scanner scanner = new Scanner(System.in);
    System.out.println("----MENU----");
    System.out.println("Enter 'M' for Margherita");
    System.out.println("Enter 'P' for Pepperoni");
    System.out.println("Enter 'V' for Veggie");
    System.out.println("Enter 'C' for Cheese");
    System.out.println("Enter your choice: ");

    String choice = scanner.nextLine();
    char c = choice.charAt(0); //first character of your choice.

    switch (c){
        case 'M':
            System.out.println("Cost of Margherita $8.50");
            break;
        case 'P':
            System.out.println("Cost of Pepperoni $9.75");
            break;
        case 'V':
            System.out.println("Cost of Veggie $9.00");
            break;
        case 'C':
            System.out.println("Cost of Cheese $7.50");
            break;
        default:
            System.out.println("Invalid choice");
    }









}
}
