import java.util.Scanner;
class ques1 {
    public static void main(String[] args) {
        Scanner opera = new Scanner(System.in);

        System.out.println("first number: ");
        double num1 = opera.nextDouble();

        System.out.println("second number: ");
        double num2 = opera.nextDouble();

        System.out.println("Enter operatotion: ");
        char operator = opera.next().charAt(0);

        double result;

        switch (operator) {
            case '+':
                result = num1 + num2;
                System.out.println(num1 + " + " + num2 + " = " + result);
                break;
            case '-':
                result = num1 - num2;
                System.out.println(num1 + " - " + num2 + " = " + result);
                break;
            case '*':
                result = num1 * num2;
                System.out.println(num1 + " * " + num2 + " = " + result);
                break;
			case '/':
                if (num2 != 0) {
                    result = num1 / num2;
                    System.out.println(num1 + " / " + num2 + " = " + result);
                } else {
                    System.out.println("Division by zero is not allowed.");
                }
                break;	
            default:
                System.out.println("Invalid operator.");
                break;
        }
    }
}
