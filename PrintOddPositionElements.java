import java.util.Scanner;

public class PrintOddPositionElements {
    private final Scanner scanner = new Scanner(System.in);

    void printOddPositions() {
        int number = scanner.nextInt();
        if (number == 0) {
            return;
        }
        System.out.println(number);

        int nextNumber = scanner.nextInt();
        if (nextNumber != 0) {
            printOddPositions();
        }
    }

    public static void main(String[] args) {
        PrintOddPositionElements task = new PrintOddPositionElements();
        task.printOddPositions();
    }
}
