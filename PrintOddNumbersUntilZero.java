import java.util.Scanner;

public class PrintOddNumbersUntilZero {
    private final Scanner scanner = new Scanner(System.in);

    void printOdd() {
        int number = scanner.nextInt();
        if (number == 0) {
            return;
        }
        if (number % 2 != 0) {
            System.out.println(number);
        }
        printOdd();
    }

    public static void main(String[] args) {
        PrintOddNumbersUntilZero task = new PrintOddNumbersUntilZero();
        task.printOdd();
    }
}
