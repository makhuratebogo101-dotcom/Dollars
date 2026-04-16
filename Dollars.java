import java.util.Scanner;

public class Dollars {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of dollars: ");
        int dollars = scanner.nextInt();

        int twenties = dollars / 20;
        int tens = (dollars % 20) / 10;
        int fives = (dollars % 10) / 5;
        int ones = dollars % 5;

        System.out.println("Currency denominations:");
        System.out.println("20s: " + twenties);
        System.out.println("10s: " + tens);
        System.out.println("5s: " + fives);
        System.out.println("1s: " + ones);

        scanner.close();
    }
}