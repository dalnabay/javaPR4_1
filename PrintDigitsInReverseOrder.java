import java.util.Scanner;

public class PrintDigitsInReverseOrder {
    static void printDigits(long number) {
        System.out.println(number % 10);
        if (number >= 10) {
            printDigits(number / 10);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        printDigits(scanner.nextLong());
    }
}
