import java.util.Scanner;
class ques2 {
public static void main(String[] args) {
Scanner scanner = new Scanner(System.in);
System.out.println("Enter a number: ");
int originalNumber = scanner.nextInt();
int number = originalNumber;
int reversedNumber = 0;
int remainder;
while (number != 0) {
remainder = number % 10;
reversedNumber = reversedNumber * 10 + remainder;
number /= 10;
}
if (originalNumber == reversedNumber) {
System.out.println(originalNumber + " is a palindromic number.");
} else {
System.out.println(originalNumber + " is not a palindromic number.");
}
}
}
