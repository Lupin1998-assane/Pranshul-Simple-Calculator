
import java.util.Scanner;

public class Calculator
 {
    public static void main(String[] args) 
    {

        Scanner sc = new Scanner(System.in);

        double num1, num2, result;
        char operator;
        char choice;

        System.out.println("===== PRANSHUL SIMPLE CALCULATOR =====");

        do 
        {
            System.out.print("Enter first number: ");
            num1 = sc.nextDouble();

            System.out.print("Enter an operator (+, -, *, /): ");
            operator = sc.next().charAt(0);

            System.out.print("Enter second number: ");
            num2 = sc.nextDouble();

            switch (operator)
             {

                case '+':
                    result = num1 + num2;
                    System.out.println("Result = " + result);
                    break;

                case '-':
                    result = num1 - num2;
                    System.out.println("Result = " + result);
                    break;

                case '*':
                    result = num1 * num2;
                    System.out.println("Result = " + result);
                    break;

                case '/':
                    if (num2 != 0) {
                        result = num1 / num2;
                        System.out.println("Result = " + result);
                    }
                     else
                      {
                        System.out.println("Cannot divide by zero!");
                    }
                    break;

                default:
                    System.out.println("Invalid operator!");
            }

            System.out.print("nDo you want to calculate again? (y/n): ");
            choice = sc.next().charAt(0);

        } 
        while (choice == 'y' || choice == 'Y');

        System.out.println("Thank you for using my calculator!");

        sc.close();
    }
}
