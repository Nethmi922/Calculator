
import java.util.Scanner;

public class Main {

    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        double num1;
        double num2;
        char operation;
        double result = 0;
        boolean validOperation = true;

        System.out.print("Enter the first number: ");
        num1 = scanner.nextInt();

        System.out.print("Enter an operator(+,-,*,/,^): ");
        operation = scanner.next().charAt(0);

        System.out.print("Enter the second number: ");
        num2 = scanner.nextInt();

        System.out.println();

        switch (operation){
            case '+' -> result=num1+num2;
            case '-' -> result=num1-num2;
            case '*' -> result=num1*num2;
            case '/' -> {
                if(num2==0){
                    System.out.println();
                    System.out.println("Invalid input.Cannot divide by zero.");
                    validOperation=false;
                }
                else{
                    result=num1/num2;
                }
            }
            case '^' -> result=Math.pow(num1,num2);
            default -> {
                System.out.println("Invalid operator!");
                validOperation=false;
            }
        }
        if(validOperation){
            System.out.println("Final Result: "+ result);

        }

    }
}
