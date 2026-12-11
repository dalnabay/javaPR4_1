import java.util.Scanner;

public class PrintDigitsInOrder {
    static void printDigits(long number) {
        if (number >= 10) {
            printDigits(number / 10);
        }
        System.out.println(number % 10);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        printDigits(scanner.nextLong());
    }
}
