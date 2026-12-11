import java.util.Scanner;

public class CountOnesUntilDoubleZero {
    private final Scanner scanner = new Scanner(System.in);

    int countOnes() {
        int number = scanner.nextInt();

        if (number == 0) {
            number = scanner.nextInt();
            if (number == 0) {
                return 0;
            }
        }

        if (number == 1) {
            return 1 + countOnes();
        }
        return countOnes();
    }

    public static void main(String[] args) {
        CountOnesUntilDoubleZero task = new CountOnesUntilDoubleZero();
        System.out.println(task.countOnes());
    }
}
