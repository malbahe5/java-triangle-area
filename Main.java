import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter your base: ");
        double base = input.nextDouble();

        System.out.print("Enter your height: ");
        double height = input.nextDouble();

        if (base < 0 || height < 0) {
            System.out.println("Invalid input!");
        } else {
            double area = (base * height) / 2;
            System.out.println("The area of the triangle is " + area);
        }

        input.close();
    }
}