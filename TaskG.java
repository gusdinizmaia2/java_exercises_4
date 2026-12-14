import java.util.Scanner;

public class TaskG {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int input = scanner.nextInt();
        int accumulator = 0;
        double exp;
        double compare = 0;

        for (int i = 0; i <= input; i++) {

            exp = (double) String.valueOf(i).length();

            if (i < 10) {
                accumulator = (int) Math.pow(i, exp);
            } else {

                for (int j = i; j >= 1; j /= 10) {

                    // System.out.printf("%d \n", j);

                    compare = j % 10;

                    accumulator += (int) Math.pow(compare, exp);
                }
            }

            if (i == accumulator) {
                System.out.println(i);
            }
            accumulator = 0;
        }

    }
}
