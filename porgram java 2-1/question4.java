import java.util.Scanner;

class ques4{
    public static void main(String[] args) {
        Scanner lol = new Scanner(System.in);
        System.out.println("Enter the coefficient a: ");
        double a = lol.nextDouble();

        System.out.println("Enter the coefficient b: ");
        double b = lol.nextDouble();

        System.out.println("Enter the coefficient c: ");
        double c = lol.nextDouble();
        double discriminant = b * b - 4 * a * c;

        if (discriminant > 0) {
            double root1 = (-b + Math.sqrt(discriminant)) / (2 * a);
            double root2 = (-b - Math.sqrt(discriminant)) / (2 * a);
            System.out.println("The roots are real and different.");
            System.out.println("Root 1: " + root1);
            System.out.println("Root 2: " + root2);
        } else if (discriminant == 0) {
            double root = -b / (2 * a);
            System.out.println("The root is real and repeated.");
            System.out.println("Root: " + root);
        } else {
            double realPart = -b / (2 * a);
            double imaginaryPart = Math.sqrt(-discriminant) / (2 * a);
            System.out.println("The roots are complex and different.");
            System.out.println("Root 1: " + realPart + " + " + imaginaryPart + "i");
            System.out.println("Rot 2: " + realPart + " - " + imaginaryPart + "i");
    }
}
}